/**
 * Componente de formulário para criação e edição de empreendimentos.
 */
const FormComponent = {
    editId: null,

    /**
     * Renderiza o formulário.
     */
    async render(container, editId = null) {
        this.editId = editId;
        const isEdit = !!editId;
        let data = {};

        if (isEdit) {
            try {
                data = await API.buscarPorId(editId);
            } catch (err) {
                Notification.error('Empreendimento não encontrado.');
                window.location.hash = '#list';
                return;
            }
        }

        container.innerHTML = `
            <div class="page-header">
                <h2>${isEdit ? 'Editar Empreendimento' : 'Novo Empreendimento'}</h2>
                <p>${isEdit ? 'Atualize os dados do empreendimento' : 'Cadastre um novo empreendimento em Santa Catarina'}</p>
            </div>

            <div class="card" style="max-width: 800px;">
                <form id="empreendimentoForm" novalidate>
                    <div class="form-row">
                        <div class="form-group">
                            <label class="form-label">Nome do Empreendimento <span class="required">*</span></label>
                            <input type="text" class="form-control" id="nomeEmpreendimento" maxlength="150"
                                   value="${Utils.escapeHtml(data.nomeEmpreendimento || '')}" required>
                            <div class="form-error">Nome do empreendimento é obrigatório</div>
                        </div>
                        <div class="form-group">
                            <label class="form-label">Empreendedor Responsável <span class="required">*</span></label>
                            <input type="text" class="form-control" id="nomeEmpreendedorResponsavel" maxlength="150"
                                   value="${Utils.escapeHtml(data.nomeEmpreendedorResponsavel || '')}" required>
                            <div class="form-error">Nome do responsável é obrigatório</div>
                        </div>
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label class="form-label">Município (SC) <span class="required">*</span></label>
                            <input type="text" class="form-control" id="municipio" maxlength="100" list="municipiosList"
                                   value="${Utils.escapeHtml(data.municipio || '')}" required>
                            <datalist id="municipiosList">
                                ${[...Utils.MUNICIPIOS_SC]
            .sort((a, b) => a.localeCompare(b, 'pt-BR'))
            .map(m => `<option value="${m}">`)
            .join('')}
                            </datalist>
                            <div class="form-error">Município é obrigatório</div>
                        </div>
                        <div class="form-group">
                            <label class="form-label">Segmento <span class="required">*</span></label>
                            <select class="form-control" id="segmento" required>
                                <option value="">Selecione...</option>
                                ${[...Utils.SEGMENTOS]
            .sort((a, b) => Utils.segmentoLabel(a).localeCompare(Utils.segmentoLabel(b), 'pt-BR'))
            .map(s => `<option value="${s}" ${data.segmento === s ? 'selected' : ''}>${Utils.segmentoLabel(s)}</option>`)
            .join('')}
                            </select>
                            <div class="form-error">Segmento é obrigatório</div>
                        </div>
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label class="form-label">Contato <span class="required">*</span></label>
                            <input type="text" class="form-control" id="contato" maxlength="150"
                                   placeholder="E-mail ou telefone" value="${Utils.escapeHtml(data.contato || '')}" required>
                            <div class="form-error">Contato é obrigatório</div>
                        </div>
                        <div class="form-group">
                            <label class="form-label">Status <span class="required">*</span></label>
                            <select class="form-control" id="status" required>
                                <option value="">Selecione...</option>
                                <option value="ATIVO" ${data.status === 'ATIVO' || !isEdit ? 'selected' : ''}>Ativo</option>
                                <option value="INATIVO" ${data.status === 'INATIVO' ? 'selected' : ''}>Inativo</option>
                            </select>
                            <div class="form-error">Status é obrigatório</div>
                        </div>
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label class="form-label">Latitude</label>
                            <input type="number" step="any" class="form-control" id="latitude"
                                   placeholder="Ex: -27.5954" value="${data.latitude || ''}">
                            <div class="form-hint">Opcional — coordenada para exibição no mapa</div>
                        </div>
                        <div class="form-group">
                            <label class="form-label">Longitude</label>
                            <input type="number" step="any" class="form-control" id="longitude"
                                   placeholder="Ex: -48.5480" value="${data.longitude || ''}">
                            <div class="form-hint">Opcional — coordenada para exibição no mapa</div>
                        </div>
                    </div>

                    <div class="btn-group" style="margin-top: var(--space-6)">
                        <button type="submit" class="btn btn-primary btn-lg" id="submitBtn">
                            ${isEdit ? 'Salvar Alterações' : 'Cadastrar Empreendimento'}
                        </button>
                        <button type="button" class="btn btn-secondary btn-lg" onclick="window.location.hash='#list'">
                            Cancelar
                        </button>
                    </div>
                </form>
            </div>
        `;

        this._bindForm();
    },

    /**
     * Vincula evento de submit do formulário.
     */
    _bindForm() {
        const form = document.getElementById('empreendimentoForm');
        if (!form) return;

        // Validação em tempo real
        form.querySelectorAll('.form-control[required]').forEach(input => {
            input.addEventListener('blur', () => this._validateField(input));
            input.addEventListener('input', () => {
                if (input.classList.contains('is-invalid')) {
                    this._validateField(input);
                }
            });
        });

        form.addEventListener('submit', async (e) => {
            e.preventDefault();
            if (!this._validateForm()) return;

            const btn = document.getElementById('submitBtn');
            btn.disabled = true;
            btn.textContent = 'Salvando...';

            const dados = {
                nomeEmpreendimento: document.getElementById('nomeEmpreendimento').value.trim(),
                nomeEmpreendedorResponsavel: document.getElementById('nomeEmpreendedorResponsavel').value.trim(),
                municipio: document.getElementById('municipio').value.trim(),
                segmento: document.getElementById('segmento').value,
                contato: document.getElementById('contato').value.trim(),
                status: document.getElementById('status').value,
                latitude: document.getElementById('latitude').value || null,
                longitude: document.getElementById('longitude').value || null
            };

            try {
                if (this.editId) {
                    await API.atualizar(this.editId, dados);
                    Notification.success('Empreendimento atualizado com sucesso!');
                } else {
                    await API.criar(dados);
                    Notification.success('Empreendimento cadastrado com sucesso!');
                }
                window.location.hash = '#list';
            } catch (err) {
                btn.disabled = false;
                btn.textContent = this.editId ? 'Salvar Alterações' : 'Cadastrar Empreendimento';

                if (err.data && err.data.erros) {
                    err.data.erros.forEach(e => Notification.error(e));
                } else {
                    Notification.error(err.message || 'Erro ao salvar');
                }
            }
        });
    },

    /**
     * Valida um campo individual.
     */
    _validateField(input) {
        const value = input.value.trim();
        const isValid = input.tagName === 'SELECT' ? value !== '' : value.length > 0;
        input.classList.toggle('is-invalid', !isValid);
        return isValid;
    },

    /**
     * Valida todos os campos obrigatórios.
     */
    _validateForm() {
        let valid = true;
        document.querySelectorAll('#empreendimentoForm .form-control[required]').forEach(input => {
            if (!this._validateField(input)) valid = false;
        });
        if (!valid) Notification.warning('Preencha todos os campos obrigatórios.');
        return valid;
    }
};

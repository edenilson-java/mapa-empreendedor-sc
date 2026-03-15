/**
 * Componente de listagem de empreendimentos.
 */
const ListComponent = {
    currentPage: 0,
    currentFilters: {},

    /**
     * Renderiza a página de listagem.
     */
    async render(container) {
        container.innerHTML = `
            <div class="page-header">
                <h2>Empreendimentos</h2>
                <p>Gerencie os empreendimentos cadastrados em Santa Catarina</p>
            </div>

            <div class="card">
                <div class="filters-bar">
                    <div class="filter-group" style="flex:1">
                        <label>Pesquisar</label>
                        <input type="text" class="form-control search-input" id="filterTermo"
                               placeholder="Buscar por nome ou responsável..." value="${Utils.escapeHtml(this.currentFilters.termo || '')}">
                    </div>
                    <div class="filter-group">
                        <label>Município</label>
                        <select class="form-control" id="filterMunicipio">
                            <option value="">Todos</option>
                        </select>
                    </div>
                    <div class="filter-group">
                        <label>Segmento</label>
                        <select class="form-control" id="filterSegmento">
                            <option value="">Todos</option>
                            ${[...Utils.SEGMENTOS]
            .sort((a, b) => Utils.segmentoLabel(a).localeCompare(Utils.segmentoLabel(b), 'pt-BR'))
            .map(s => `<option value="${s}" ${this.currentFilters.segmento === s ? 'selected' : ''}>${Utils.segmentoLabel(s)}</option>`)
            .join('')}
                        </select>
                    </div>
                    <div class="filter-group">
                        <label>Status</label>
                        <select class="form-control" id="filterStatus">
                            <option value="">Todos</option>
                            <option value="ATIVO" ${this.currentFilters.status === 'ATIVO' ? 'selected' : ''}>Ativo</option>
                            <option value="INATIVO" ${this.currentFilters.status === 'INATIVO' ? 'selected' : ''}>Inativo</option>
                        </select>
                    </div>
                    <div class="filter-group">
                        <label>&nbsp;</label>
                        <button class="btn btn-accent btn-sm" onclick="ListComponent.exportCsv()" title="Exportar CSV">
                            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" width="16" height="16"><path d="M21 15v4a2 2 0 01-2 2H5a2 2 0 01-2-2v-4"/><polyline points="7 10 12 15 17 10"/><line x1="12" y1="15" x2="12" y2="3"/></svg>
                            CSV
                        </button>
                    </div>
                </div>

                <div id="listContent">
                    <div class="loading"><div class="spinner"></div></div>
                </div>
            </div>
        `;

        this._populateMunicipios();
        this._bindFilters();
        await this.loadData();
    },

    /**
     * Popula municípios no filtro a partir dos dados existentes.
     */
    async _populateMunicipios() {
        try {
            const data = await API.listar({ size: 1000 });
            const municipios = [...new Set(data.content.map(e => e.municipio))]
                .sort((a, b) => a.localeCompare(b, 'pt-BR'));
            const select = document.getElementById('filterMunicipio');
            if (select) {
                municipios.forEach(m => {
                    const opt = document.createElement('option');
                    opt.value = m;
                    opt.textContent = m;
                    if (this.currentFilters.municipio === m) opt.selected = true;
                    select.appendChild(opt);
                });
            }
        } catch (e) { /* ignore */ }
    },

    /**
     * Vincula eventos dos filtros.
     */
    _bindFilters() {
        const search = document.getElementById('filterTermo');
        if (search) {
            search.addEventListener('input', Utils.debounce(() => {
                this.currentFilters.termo = search.value;
                this.currentPage = 0;
                this.loadData();
            }));
        }

        ['filterMunicipio', 'filterSegmento', 'filterStatus'].forEach(id => {
            const el = document.getElementById(id);
            if (el) {
                el.addEventListener('change', () => {
                    this.currentFilters[id.replace('filter', '').toLowerCase()] = el.value;
                    this.currentPage = 0;
                    this.loadData();
                });
            }
        });
    },

    /**
     * Carrega dados da API e renderiza a tabela.
     */
    async loadData() {
        const content = document.getElementById('listContent');
        if (!content) return;

        try {
            const data = await API.listar({
                ...this.currentFilters,
                page: this.currentPage,
                size: 10,
                sort: 'nomeEmpreendimento,asc'
            });

            if (data.content.length === 0) {
                content.innerHTML = `
                    <div class="empty-state">
                        <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5"><circle cx="11" cy="11" r="8"/><line x1="21" y1="21" x2="16.65" y2="16.65"/></svg>
                        <h3>Nenhum empreendimento encontrado</h3>
                        <p>Tente ajustar os filtros ou <a href="#create" style="color: var(--primary-500); font-weight: 500;">cadastre um novo</a>.</p>
                    </div>
                `;
                return;
            }

            content.innerHTML = `
                <div class="table-wrapper">
                    <table class="table">
                        <thead>
                            <tr>
                                <th>Empreendimento</th>
                                <th>Responsável</th>
                                <th>Município</th>
                                <th>Segmento</th>
                                <th>Status</th>
                                <th>Ações</th>
                            </tr>
                        </thead>
                        <tbody>
                            ${data.content.map(e => `
                                <tr>
                                    <td><strong>${Utils.escapeHtml(e.nomeEmpreendimento)}</strong></td>
                                    <td>${Utils.escapeHtml(e.nomeEmpreendedorResponsavel)}</td>
                                    <td>${Utils.escapeHtml(e.municipio)}</td>
                                    <td><span class="${Utils.segmentoBadgeClass(e.segmento)}">${Utils.segmentoLabel(e.segmento)}</span></td>
                                    <td><span class="${Utils.statusBadgeClass(e.status)}">${Utils.statusLabel(e.status)}</span></td>
                                    <td class="actions">
                                        <button class="btn-icon" onclick="window.location.hash='#detail/${e.id}'" title="Ver detalhes">
                                            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" width="16" height="16"><path d="M1 12s4-8 11-8 11 8 11 8-4 8-11 8-11-8-11-8z"/><circle cx="12" cy="12" r="3"/></svg>
                                        </button>
                                        <button class="btn-icon" onclick="window.location.hash='#edit/${e.id}'" title="Editar">
                                            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" width="16" height="16"><path d="M11 4H4a2 2 0 00-2 2v14a2 2 0 002 2h14a2 2 0 002-2v-7"/><path d="M18.5 2.5a2.121 2.121 0 013 3L12 15l-4 1 1-4 9.5-9.5z"/></svg>
                                        </button>
                                        <button class="btn-icon" onclick="ListComponent.confirmDelete(${e.id}, '${Utils.escapeHtml(e.nomeEmpreendimento).replace(/'/g, "\\'")}')" title="Excluir" style="color: var(--danger)">
                                            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" width="16" height="16"><polyline points="3 6 5 6 21 6"/><path d="M19 6v14a2 2 0 01-2 2H7a2 2 0 01-2-2V6m3 0V4a2 2 0 012-2h4a2 2 0 012 2v2"/></svg>
                                        </button>
                                    </td>
                                </tr>
                            `).join('')}
                        </tbody>
                    </table>
                </div>
                ${this._renderPagination(data)}
            `;
        } catch (err) {
            content.innerHTML = `<div class="empty-state"><h3>Erro ao carregar dados</h3><p>${Utils.escapeHtml(err.message)}</p></div>`;
            Notification.error(err.message);
        }
    },

    /**
     * Renderiza controles de paginação.
     */
    _renderPagination(data) {
        if (data.totalPages <= 1) return '';

        let html = '<div class="pagination">';
        html += `<button class="pagination-btn" onclick="ListComponent.goToPage(${data.number - 1})" ${data.first ? 'disabled' : ''}>‹</button>`;

        for (let i = 0; i < data.totalPages; i++) {
            if (data.totalPages > 7 && Math.abs(i - data.number) > 2 && i !== 0 && i !== data.totalPages - 1) {
                if (i === 1 || i === data.totalPages - 2) html += '<span class="pagination-info">…</span>';
                continue;
            }
            html += `<button class="pagination-btn ${i === data.number ? 'active' : ''}" onclick="ListComponent.goToPage(${i})">${i + 1}</button>`;
        }

        html += `<button class="pagination-btn" onclick="ListComponent.goToPage(${data.number + 1})" ${data.last ? 'disabled' : ''}>›</button>`;
        html += `<span class="pagination-info">${data.totalElements} registro(s)</span>`;
        html += '</div>';
        return html;
    },

    /**
     * Navega para uma página específica.
     */
    goToPage(page) {
        this.currentPage = page;
        this.loadData();
    },

    /**
     * Exibe modal de confirmação de exclusão.
     */
    confirmDelete(id, nome) {
        App.showModal(
            'Excluir Empreendimento',
            `Tem certeza que deseja excluir <strong>${nome}</strong>? Esta ação não pode ser desfeita.`,
            async () => {
                try {
                    await API.excluir(id);
                    Notification.success('Empreendimento excluído com sucesso!');
                    this.loadData();
                } catch (err) {
                    Notification.error(err.message || 'Erro ao excluir');
                }
            }
        );
    },

    /**
     * Exporta todos os empreendimentos em CSV.
     */
    async exportCsv() {
        try {
            const data = await API.listar({ ...this.currentFilters, size: 10000 });
            if (data.content.length === 0) {
                Notification.warning('Nenhum dado para exportar.');
                return;
            }
            Utils.downloadCsv(data.content);
            Notification.success(`${data.content.length} registro(s) exportado(s) com sucesso!`);
        } catch (err) {
            Notification.error('Erro ao exportar CSV.');
        }
    }
};

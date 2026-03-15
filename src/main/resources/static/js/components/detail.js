/**
 * Componente de visualização de detalhes de um empreendimento.
 */
const DetailComponent = {
    miniMap: null,

    /**
     * Renderiza a visualização detalhada.
     */
    async render(container, id) {
        try {
            const data = await API.buscarPorId(id);

            container.innerHTML = `
                <div class="page-header">
                    <h2>Detalhes do Empreendimento</h2>
                </div>

                <div class="card" style="max-width: 900px;">
                    <div class="detail-header">
                        <div>
                            <h3 style="font-size: var(--font-size-xl); margin-bottom: var(--space-2);">${Utils.escapeHtml(data.nomeEmpreendimento)}</h3>
                            <span class="${Utils.statusBadgeClass(data.status)}">${Utils.statusLabel(data.status)}</span>
                            <span class="${Utils.segmentoBadgeClass(data.segmento)}" style="margin-left: var(--space-2);">${Utils.segmentoLabel(data.segmento)}</span>
                        </div>
                        <div class="btn-group">
                            <button class="btn btn-primary btn-sm" onclick="window.location.hash='#edit/${data.id}'">
                                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" width="14" height="14"><path d="M11 4H4a2 2 0 00-2 2v14a2 2 0 002 2h14a2 2 0 002-2v-7"/><path d="M18.5 2.5a2.121 2.121 0 013 3L12 15l-4 1 1-4 9.5-9.5z"/></svg>
                                Editar
                            </button>
                            <button class="btn btn-secondary btn-sm" onclick="window.location.hash='#list'">Voltar</button>
                        </div>
                    </div>

                    <div class="detail-grid">
                        <div class="detail-field">
                            <div class="detail-label">Empreendedor Responsável</div>
                            <div class="detail-value">${Utils.escapeHtml(data.nomeEmpreendedorResponsavel)}</div>
                        </div>
                        <div class="detail-field">
                            <div class="detail-label">Município</div>
                            <div class="detail-value">${Utils.escapeHtml(data.municipio)}, SC</div>
                        </div>
                        <div class="detail-field">
                            <div class="detail-label">Contato</div>
                            <div class="detail-value">${Utils.escapeHtml(data.contato)}</div>
                        </div>
                        <div class="detail-field">
                            <div class="detail-label">Segmento</div>
                            <div class="detail-value">${Utils.segmentoLabel(data.segmento)}</div>
                        </div>
                        <div class="detail-field">
                            <div class="detail-label">Status</div>
                            <div class="detail-value">${Utils.statusLabel(data.status)}</div>
                        </div>
                        <div class="detail-field">
                            <div class="detail-label">Coordenadas</div>
                            <div class="detail-value">${data.latitude && data.longitude ? `${data.latitude}, ${data.longitude}` : 'Não informadas'}</div>
                        </div>
                        <div class="detail-field">
                            <div class="detail-label">Data de Cadastro</div>
                            <div class="detail-value">${Utils.formatDate(data.dataCadastro)}</div>
                        </div>
                        <div class="detail-field">
                            <div class="detail-label">Última Atualização</div>
                            <div class="detail-value">${Utils.formatDate(data.dataAtualizacao)}</div>
                        </div>
                    </div>

                    ${data.latitude && data.longitude ? `
                        <div style="margin-top: var(--space-6); padding-top: var(--space-4); border-top: 1px solid var(--gray-200);">
                            <h4 style="margin-bottom: var(--space-3); color: var(--gray-700);">Localização</h4>
                            <div class="detail-map" id="detailMap"></div>
                        </div>
                    ` : ''}
                </div>
            `;

            if (data.latitude && data.longitude) {
                this._initMiniMap(data);
            }
        } catch (err) {
            container.innerHTML = `<div class="empty-state"><h3>Empreendimento não encontrado</h3><p><a href="#list" style="color:var(--primary-500)">Voltar à listagem</a></p></div>`;
        }
    },

    /**
     * Inicializa mini-mapa na visualização de detalhes.
     */
    _initMiniMap(data) {
        setTimeout(() => {
            const mapEl = document.getElementById('detailMap');
            if (!mapEl) return;

            if (this.miniMap) { this.miniMap.remove(); }

            this.miniMap = L.map(mapEl).setView([data.latitude, data.longitude], 13);
            L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
                attribution: '© OpenStreetMap'
            }).addTo(this.miniMap);

            const color = Utils.SEGMENT_COLORS[data.segmento] || '#666';
            L.circleMarker([data.latitude, data.longitude], {
                radius: 10, fillColor: color, color: '#fff',
                weight: 2, opacity: 1, fillOpacity: 0.8
            }).addTo(this.miniMap);
        }, 100);
    }
};

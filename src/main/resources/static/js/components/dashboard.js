/**
 * Componente de dashboard com estatísticas.
 */
const DashboardComponent = {

    /**
     * Renderiza o dashboard.
     */
    async render(container) {
        container.innerHTML = `
            <div class="page-header">
                <h2>Dashboard</h2>
                <p>Visão geral dos empreendimentos em Santa Catarina</p>
            </div>
            <div class="loading"><div class="spinner"></div></div>
        `;

        try {
            const stats = await API.estatisticas();

            const ativos = stats.porStatus['ATIVO'] || 0;
            const inativos = stats.porStatus['INATIVO'] || 0;

            container.innerHTML = `
                <div class="page-header">
                    <h2>Dashboard</h2>
                    <p>Visão geral dos empreendimentos em Santa Catarina</p>
                </div>

                <div class="stats-grid">
                    <div class="stat-card">
                        <div class="stat-icon total">
                            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="3" y="3" width="7" height="7" rx="1"/><rect x="14" y="3" width="7" height="7" rx="1"/><rect x="3" y="14" width="7" height="7" rx="1"/><rect x="14" y="14" width="7" height="7" rx="1"/></svg>
                        </div>
                        <div>
                            <div class="stat-value">${stats.total}</div>
                            <div class="stat-label">Total de Empreendimentos</div>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon active">
                            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 11-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg>
                        </div>
                        <div>
                            <div class="stat-value">${ativos}</div>
                            <div class="stat-label">Ativos</div>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon inactive">
                            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg>
                        </div>
                        <div>
                            <div class="stat-value">${inativos}</div>
                            <div class="stat-label">Inativos</div>
                        </div>
                    </div>
                </div>

                <div class="dashboard-grid">
                    <div class="chart-card">
                        <div class="chart-title">Distribuição por Segmento</div>
                        <div class="bar-chart">
                            ${this._renderSegmentBars(stats)}
                        </div>
                    </div>
                    <div class="chart-card">
                        <div class="chart-title">Top Municípios</div>
                        <ol class="ranking-list">
                            ${this._renderMunicipioRanking(stats)}
                        </ol>
                    </div>
                </div>
            `;
        } catch (err) {
            container.innerHTML = `<div class="empty-state"><h3>Erro ao carregar estatísticas</h3><p>${Utils.escapeHtml(err.message)}</p></div>`;
        }
    },

    /**
     * Renderiza barras de segmento.
     */
    _renderSegmentBars(stats) {
        const segmentos = stats.porSegmento || {};
        const max = Math.max(...Object.values(segmentos), 1);

        return Utils.SEGMENTOS.map(seg => {
            const count = segmentos[seg] || 0;
            const pct = Math.round((count / max) * 100);
            return `
                <div class="bar-item">
                    <span class="bar-label">${Utils.segmentoLabel(seg)}</span>
                    <div class="bar-track">
                        <div class="bar-fill ${seg.toLowerCase()}" style="width: ${pct}%">${count}</div>
                    </div>
                </div>
            `;
        }).join('');
    },

    /**
     * Renderiza ranking de municípios.
     */
    _renderMunicipioRanking(stats) {
        const municipios = stats.porMunicipio || {};
        const entries = Object.entries(municipios);

        if (entries.length === 0) {
            return '<li style="color: var(--gray-500); padding: var(--space-4);">Nenhum dado disponível</li>';
        }

        return entries.map(([nome, count]) => `
            <li class="ranking-item">
                <span class="ranking-name">${Utils.escapeHtml(nome)}</span>
                <span class="ranking-count">${count}</span>
            </li>
        `).join('');
    }
};

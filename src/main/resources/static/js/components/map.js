/**
 * Componente de mapa interativo com Leaflet.
 */
const MapComponent = {
    map: null,

    /**
     * Renderiza o mapa interativo.
     */
    async render(container) {
        container.innerHTML = `
            <div class="page-header">
                <h2>Mapa Interativo</h2>
                <p>Visualize os empreendimentos catarinenses no mapa</p>
            </div>

            <div class="card">
                <div class="map-container" id="mapContainer"></div>
                <div class="map-legend">
                    <div class="legend-item"><div class="legend-dot tecnologia"></div>Tecnologia</div>
                    <div class="legend-item"><div class="legend-dot comercio"></div>Comércio</div>
                    <div class="legend-item"><div class="legend-dot industria"></div>Indústria</div>
                    <div class="legend-item"><div class="legend-dot servicos"></div>Serviços</div>
                    <div class="legend-item"><div class="legend-dot agronegocio"></div>Agronegócio</div>
                </div>
            </div>
        `;

        await this._initMap();
    },

    /**
     * Inicializa o mapa Leaflet e carrega marcadores.
     */
    async _initMap() {
        setTimeout(async () => {
            const mapEl = document.getElementById('mapContainer');
            if (!mapEl) return;

            if (this.map) { this.map.remove(); this.map = null; }

            this.map = L.map(mapEl).setView([-27.5, -49.5], 7);

            L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
                attribution: '© <a href="https://www.openstreetmap.org/copyright">OpenStreetMap</a> contributors',
                maxZoom: 18
            }).addTo(this.map);

            try {
                const data = await API.listar({ size: 10000 });
                let count = 0;

                data.content.forEach(e => {
                    if (e.latitude && e.longitude) {
                        const color = Utils.SEGMENT_COLORS[e.segmento] || '#666';

                        const marker = L.circleMarker([e.latitude, e.longitude], {
                            radius: 9,
                            fillColor: color,
                            color: '#ffffff',
                            weight: 2,
                            opacity: 1,
                            fillOpacity: 0.85
                        }).addTo(this.map);

                        marker.bindPopup(`
                            <div class="map-popup-title">${Utils.escapeHtml(e.nomeEmpreendimento)}</div>
                            <div class="map-popup-info">
                                <strong>Responsável:</strong> ${Utils.escapeHtml(e.nomeEmpreendedorResponsavel)}<br>
                                <strong>Município:</strong> ${Utils.escapeHtml(e.municipio)}<br>
                                <strong>Segmento:</strong> ${Utils.segmentoLabel(e.segmento)}<br>
                                <strong>Status:</strong> ${Utils.statusLabel(e.status)}<br>
                                <strong>Contato:</strong> ${Utils.escapeHtml(e.contato)}
                            </div>
                        `, { maxWidth: 280 });

                        count++;
                    }
                });

                if (count === 0) {
                    Notification.info('Nenhum empreendimento com coordenadas para exibir no mapa.');
                }

            } catch (err) {
                Notification.error('Erro ao carregar empreendimentos no mapa.');
            }
        }, 100);
    }
};

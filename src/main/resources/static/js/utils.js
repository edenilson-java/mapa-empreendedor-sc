/**
 * Utilitários gerais para a interface do Mapa Empreendedor SC.
 */
const Utils = {
    /**
     * Formata data ISO para formato brasileiro.
     */
    formatDate(dateStr) {
        if (!dateStr) return '—';
        const d = new Date(dateStr);
        return d.toLocaleDateString('pt-BR', {
            day: '2-digit', month: '2-digit', year: 'numeric',
            hour: '2-digit', minute: '2-digit'
        });
    },

    /**
     * Retorna label amigável para o segmento.
     */
    segmentoLabel(segmento) {
        const labels = {
            'TECNOLOGIA': 'Tecnologia',
            'COMERCIO': 'Comércio',
            'INDUSTRIA': 'Indústria',
            'SERVICOS': 'Serviços',
            'AGRONEGOCIO': 'Agronegócio'
        };
        return labels[segmento] || segmento;
    },

    /**
     * Retorna label amigável para o status.
     */
    statusLabel(status) {
        return status === 'ATIVO' ? 'Ativo' : 'Inativo';
    },

    /**
     * Retorna classe CSS para o badge de segmento.
     */
    segmentoBadgeClass(segmento) {
        return `badge badge-segmento badge-${segmento.toLowerCase()}`;
    },

    /**
     * Retorna classe CSS para o badge de status.
     */
    statusBadgeClass(status) {
        return `badge badge-${status.toLowerCase()}`;
    },

    /**
     * Lista de segmentos disponíveis.
     */
    SEGMENTOS: ['TECNOLOGIA', 'COMERCIO', 'INDUSTRIA', 'SERVICOS', 'AGRONEGOCIO'],

    /**
     * Lista de municípios de SC para sugestão e validação.
     */
    MUNICIPIOS_SC: [
        'Florianópolis', 'Joinville', 'Blumenau', 'Chapecó', 'Criciúma',
        'Itajaí', 'Lages', 'Balneário Camboriú', 'Jaraguá do Sul', 'São José',
        'Palhoça', 'Brusque', 'Tubarão', 'São Bento do Sul', 'Caçador',
        'Concórdia', 'Navegantes', 'Rio do Sul', 'Gaspar', 'Camboriú',
        'Biguaçu', 'Araranguá', 'Canoinhas', 'Mafra', 'Videira',
        'Xanxerê', 'Indaial', 'Itapema', 'Penha', 'Guaramirim'
    ],

    /**
     * Debounce para busca.
     */
    debounce(fn, delay = 400) {
        let timer;
        return (...args) => {
            clearTimeout(timer);
            timer = setTimeout(() => fn(...args), delay);
        };
    },

    /**
     * Escapa HTML para prevenir XSS.
     */
    escapeHtml(str) {
        if (!str) return '';
        const div = document.createElement('div');
        div.textContent = str;
        return div.innerHTML;
    },

    /**
     * Gera CSV e dispara download.
     */
    downloadCsv(data, filename = 'empreendimentos.csv') {
        const headers = ['ID', 'Nome', 'Responsável', 'Município', 'Segmento', 'Contato', 'Status', 'Latitude', 'Longitude'];
        const rows = data.map(e => [
            e.id, e.nomeEmpreendimento, e.nomeEmpreendedorResponsavel,
            e.municipio, Utils.segmentoLabel(e.segmento), e.contato,
            Utils.statusLabel(e.status), e.latitude || '', e.longitude || ''
        ]);

        let csv = '\ufeff' + headers.join(';') + '\n';
        rows.forEach(row => {
            csv += row.map(v => `"${String(v).replace(/"/g, '""')}"`).join(';') + '\n';
        });

        const blob = new Blob([csv], { type: 'text/csv;charset=utf-8;' });
        const link = document.createElement('a');
        link.href = URL.createObjectURL(blob);
        link.download = filename;
        link.click();
        URL.revokeObjectURL(link.href);
    },

    /**
     * Cores dos marcadores por segmento.
     */
    SEGMENT_COLORS: {
        'TECNOLOGIA': '#1565c0',
        'COMERCIO': '#e65100',
        'INDUSTRIA': '#7b1fa2',
        'SERVICOS': '#00695c',
        'AGRONEGOCIO': '#33691e'
    }
};

/**
 * Cliente HTTP para a API REST do Mapa Empreendedor SC.
 * Centraliza todas as chamadas à API com tratamento de erros padronizado.
 */
const API = {
    BASE_URL: '/api/empreendimentos',

    /**
     * Realiza requisição HTTP genérica.
     */
    async request(url, options = {}) {
        try {
            const response = await fetch(url, {
                headers: { 'Content-Type': 'application/json', ...options.headers },
                ...options
            });

            if (response.status === 204) return null;

            const data = await response.json();

            if (!response.ok) {
                const error = new Error(data.mensagem || 'Erro na requisição');
                error.status = response.status;
                error.data = data;
                throw error;
            }

            return data;
        } catch (err) {
            if (err.status) throw err;
            throw new Error('Erro de conexão com o servidor. Verifique se a aplicação está rodando.');
        }
    },

    /**
     * Cadastra um novo empreendimento.
     */
    async criar(dados) {
        return this.request(this.BASE_URL, {
            method: 'POST',
            body: JSON.stringify(dados)
        });
    },

    /**
     * Lista empreendimentos com filtros e paginação.
     */
    async listar(params = {}) {
        const query = new URLSearchParams();
        if (params.termo) query.set('termo', params.termo);
        if (params.municipio) query.set('municipio', params.municipio);
        if (params.segmento) query.set('segmento', params.segmento);
        if (params.status) query.set('status', params.status);
        query.set('page', params.page || 0);
        query.set('size', params.size || 10);
        if (params.sort) query.set('sort', params.sort);

        return this.request(`${this.BASE_URL}?${query.toString()}`);
    },

    /**
     * Busca empreendimento por ID.
     */
    async buscarPorId(id) {
        return this.request(`${this.BASE_URL}/${id}`);
    },

    /**
     * Atualiza um empreendimento existente.
     */
    async atualizar(id, dados) {
        return this.request(`${this.BASE_URL}/${id}`, {
            method: 'PUT',
            body: JSON.stringify(dados)
        });
    },

    /**
     * Exclui um empreendimento.
     */
    async excluir(id) {
        return this.request(`${this.BASE_URL}/${id}`, {
            method: 'DELETE'
        });
    },

    /**
     * Obtém estatísticas gerais.
     */
    async estatisticas() {
        return this.request(`${this.BASE_URL}/estatisticas`);
    }
};

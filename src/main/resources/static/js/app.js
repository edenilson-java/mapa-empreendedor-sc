/**
 * Módulo principal do Mapa Empreendedor SC.
 * Gerencia roteamento SPA e inicialização.
 */
const App = {
    /**
     * Inicializa a aplicação.
     */
    init() {
        window.addEventListener('hashchange', () => this.route());
        document.getElementById('mobileMenuBtn')?.addEventListener('click', () => {
            document.querySelector('.header-nav')?.classList.toggle('open');
        });

        // Fecha menu ao navegar
        document.querySelectorAll('.nav-link').forEach(link => {
            link.addEventListener('click', () => {
                document.querySelector('.header-nav')?.classList.remove('open');
            });
        });

        // Rota inicial
        if (!window.location.hash || window.location.hash === '#') {
            window.location.hash = '#list';
        } else {
            this.route();
        }
    },

    /**
     * Gerencia roteamento por hash.
     */
    async route() {
        const hash = window.location.hash || '#list';
        const container = document.getElementById('mainContent');
        if (!container) return;

        // Fecha menu mobile
        document.querySelector('.header-nav')?.classList.remove('open');

        // Atualiza nav ativa
        document.querySelectorAll('.nav-link').forEach(link => {
            link.classList.toggle('active', hash.startsWith(`#${link.dataset.page}`));
        });

        // Scroll ao topo
        window.scrollTo(0, 0);

        // Loading
        container.innerHTML = '<div class="loading"><div class="spinner"></div></div>';

        // Roteamento
        if (hash === '#list') {
            ListComponent.currentPage = 0;
            await ListComponent.render(container);
        } else if (hash === '#create') {
            await FormComponent.render(container);
        } else if (hash.startsWith('#edit/')) {
            const id = hash.split('/')[1];
            await FormComponent.render(container, id);
        } else if (hash.startsWith('#detail/')) {
            const id = hash.split('/')[1];
            await DetailComponent.render(container, id);
        } else if (hash === '#map') {
            await MapComponent.render(container);
        } else if (hash === '#dashboard') {
            await DashboardComponent.render(container);
        } else {
            container.innerHTML = '<div class="empty-state"><h3>Página não encontrada</h3><p><a href="#list" style="color:var(--primary-500)">Ir para listagem</a></p></div>';
        }
    },

    /**
     * Exibe modal de confirmação.
     */
    showModal(title, message, onConfirm) {
        const modal = document.getElementById('confirmModal');
        document.getElementById('confirmTitle').textContent = title;
        document.getElementById('confirmMessage').innerHTML = message;
        const btn = document.getElementById('confirmBtn');
        btn.onclick = async () => {
            await onConfirm();
            this.closeModal();
        };
        modal.classList.add('show');
    },

    /**
     * Fecha modal de confirmação.
     */
    closeModal() {
        document.getElementById('confirmModal')?.classList.remove('show');
    }
};

// Inicializa ao carregar a página
document.addEventListener('DOMContentLoaded', () => App.init());

/**
 * Sistema de notificações toast.
 */
const Notification = {
    /**
     * Exibe toast de sucesso.
     */
    success(message) {
        this._show(message, 'success', '✓');
    },

    /**
     * Exibe toast de erro.
     */
    error(message) {
        this._show(message, 'error', '✕');
    },

    /**
     * Exibe toast de aviso.
     */
    warning(message) {
        this._show(message, 'warning', '⚠');
    },

    /**
     * Exibe toast informativo.
     */
    info(message) {
        this._show(message, 'info', 'ℹ');
    },

    /**
     * Cria e exibe um toast.
     */
    _show(message, type, icon) {
        const container = document.getElementById('toastContainer');
        const toast = document.createElement('div');
        toast.className = `toast toast-${type}`;
        toast.innerHTML = `
            <span class="toast-icon">${icon}</span>
            <span class="toast-message">${Utils.escapeHtml(message)}</span>
            <button class="toast-close" onclick="this.parentElement.classList.add('removing'); setTimeout(() => this.parentElement.remove(), 300)">&times;</button>
        `;
        container.appendChild(toast);

        setTimeout(() => {
            if (toast.parentElement) {
                toast.classList.add('removing');
                setTimeout(() => toast.remove(), 300);
            }
        }, 4000);
    }
};

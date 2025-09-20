class FilaEncadeada<T> {
    private static class No<T> {
        T valor;
        No<T> proximo;

        No(T valor) {
            this.valor = valor;
            this.proximo = null;
        }
    }

    private No<T> inicio;
    private No<T> fim;
    private int tamanho;

    public void adicionar(T valor) {
        No<T> novo = new No<>(valor);
        if (estaVazia()) {
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            fim = novo;
        }
        tamanho++;
    }

    public T remover() {
        if (estaVazia()) throw new RuntimeException("A fila está vazia!");
        T valor = inicio.valor;
        inicio = inicio.proximo;
        if (inicio == null) fim = null;
        tamanho--;
        return valor;
    }

    public boolean estaVazia() {
        return inicio == null;
    }

    public int tamanho() {
        return tamanho;
    }

    public T peek() {
        if (estaVazia()) throw new RuntimeException("Fila vazia!");
        return inicio.valor;
    }
}

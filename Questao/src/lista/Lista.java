package lista;

import basicas.Contato;

public class Lista {
    private Celula primeira;
    private Celula ultima;
    private int totalDeElementos;

    public Lista() {
        this.primeira = null;
        this.ultima = null;
        this.totalDeElementos = 0;
    }

    private boolean posicaoValida(int posicao) {
        return posicao >= 0 && posicao < this.totalDeElementos;
    }

    private Celula pegaCelula(int posicao) {
        if (!posicaoValida(posicao)) {
            throw new IllegalArgumentException("Posição Inválida");
        }

        Celula atual = this.primeira;
        for (int i = 0; i < posicao; i++) {
            atual = atual.getProximo();
        }
        return atual;
    }

    public void adicionar(Contato contato) {
        Celula nova = new Celula(contato);

        if (this.totalDeElementos == 0) {
            this.primeira = nova;
            this.ultima = nova;
        } else {
            this.ultima.setProximo(nova);
            nova.setAnterior(this.ultima);
            this.ultima = nova;
        }
        this.totalDeElementos++;
    }

    public Contato remover() {
        if (this.totalDeElementos == 0) {
            return null;
        }

        Celula aRemover = this.primeira;
        Contato contatoRemovido = aRemover.getElemento();

        if (this.totalDeElementos == 1) {
            this.primeira = null;
            this.ultima = null;
        } else {
            this.primeira = aRemover.getProximo();
            this.primeira.setAnterior(null);
        }

        this.totalDeElementos--;
        return contatoRemovido;
    }

    public Contato removerPorPosicao(int posicao) {
        if (this.totalDeElementos == 0) {
            throw new IllegalArgumentException("Lista vazia. Não é possível remover.");
        }
        if (!posicaoValida(posicao)) {
            throw new IllegalArgumentException("Posição Inválida.");
        }

        if (posicao == 0) {
            return remover();
        }

        if (posicao == this.totalDeElementos - 1) {
            Celula aRemover = this.ultima;
            Contato contatoRemovido = aRemover.getElemento();

            this.ultima = aRemover.getAnterior();
            this.ultima.setProximo(null);

            this.totalDeElementos--;
            return contatoRemovido;
        }

        Celula aRemover = this.pegaCelula(posicao);
        Contato contatoRemovido = aRemover.getElemento();

        Celula anterior = aRemover.getAnterior();
        Celula proximo = aRemover.getProximo();

        anterior.setProximo(proximo);
        proximo.setAnterior(anterior);

        this.totalDeElementos--;
        return contatoRemovido;
    }

    public Contato pesquisarPorNome(String nome) {
        Celula atual = this.primeira;
        while (atual != null) {
            if (atual.getElemento().getNome().equalsIgnoreCase(nome)) {
                return atual.getElemento();
            }
            atual = atual.getProximo();
        }
        return null;
    }

    public void exibirLista() {
        if (this.totalDeElementos == 0) {
            System.out.println("A agenda está vazia.");
            return;
        }

        System.out.println("--- Contatos na Agenda (" + this.totalDeElementos + ") ---");
        Celula atual = this.primeira;
        int posicao = 0;
        while (atual != null) {
            System.out.println("[" + posicao + "] " + atual.getElemento());
            atual = atual.getProximo();
            posicao++;
        }
        System.out.println("-------------------------------------");
    }

    public int tamanho() {
        return this.totalDeElementos;
    }
}
package lista;

import basicas.Contato;

public class Celula {
    private Contato elemento;
    private Celula anterior;
    private Celula proximo;

    public Celula(Contato elemento) {
        this.elemento = elemento;
        this.anterior = null;
        this.proximo = null;
    }

    public Contato getElemento() {
        return elemento;
    }

    public void setElemento(Contato elemento) {
        this.elemento = elemento;
    }

    public Celula getAnterior() {
        return anterior;
    }

    public void setAnterior(Celula anterior) {
        this.anterior = anterior;
    }

    public Celula getProximo() {
        return proximo;
    }

    public void setProximo(Celula proximo) {
        this.proximo = proximo;
    }
}
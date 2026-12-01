package br.com.saude;

public abstract class Pessoa {
    private final String nome;

    protected Pessoa(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}

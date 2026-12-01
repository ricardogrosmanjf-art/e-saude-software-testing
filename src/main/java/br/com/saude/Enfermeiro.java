package br.com.saude;

public class Enfermeiro extends ProfissionalSaude {
    public Enfermeiro(String nome, String registro) { super(nome, registro); }
    @Override
    public String getFuncao() { return "Enfermeiro"; }
}

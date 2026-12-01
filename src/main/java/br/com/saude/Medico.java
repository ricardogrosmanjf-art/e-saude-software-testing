package br.com.saude;

public class Medico extends ProfissionalSaude {
    public Medico(String nome, String registro) { super(nome, registro); }
    @Override
    public String getFuncao() { return "Medico"; }
}

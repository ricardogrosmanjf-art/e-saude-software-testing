package br.com.saude;

public abstract class ProfissionalSaude extends Pessoa {
    private final String registro;
    protected ProfissionalSaude(String nome, String registro) {
        super(nome);
        this.registro = registro;
    }
    public String getRegistro() { return registro; }
    public abstract String getFuncao();
}

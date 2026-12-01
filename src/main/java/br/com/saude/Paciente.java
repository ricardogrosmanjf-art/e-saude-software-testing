package br.com.saude;

public class Paciente extends Pessoa {
    private final String prontuario;
    private final SinaisVitais sinais;

    public Paciente(String nome, String prontuario, int saturacao,
                    int frequencia, double temperatura) {
        super(nome);
        this.prontuario = prontuario;
        this.sinais = new SinaisVitais(saturacao, frequencia, temperatura);
    }

    public String getProntuario() { return prontuario; }
    public SinaisVitais getSinais() { return sinais; }
}

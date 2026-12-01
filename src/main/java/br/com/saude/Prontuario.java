package br.com.saude;

import java.util.ArrayList;
import java.util.List;
public class Prontuario {
    private final Paciente paciente;
    private final List<Atendimento> historico = new ArrayList<>();
    public Prontuario(Paciente paciente) { this.paciente = paciente; }
    public void registrar(Atendimento atendimento) { historico.add(atendimento); }
    public List<Atendimento> getHistorico() { return List.copyOf(historico); }
    public Paciente getPaciente() { return paciente; }
}

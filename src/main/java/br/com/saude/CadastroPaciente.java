package br.com.saude;

public class CadastroPaciente {
    private final PacienteRepository repositorio;
    public CadastroPaciente(PacienteRepository repositorio) { this.repositorio = repositorio; }
    public void cadastrar(Paciente paciente) {
        if (paciente.getNome().isBlank()) { throw new IllegalArgumentException("Nome obrigatório"); }
        if (paciente.getProntuario().isBlank()) { throw new IllegalArgumentException("Prontuário obrigatório"); }
        if (repositorio.existe(paciente.getProntuario())) { throw new IllegalArgumentException("Prontuário duplicado"); }
        repositorio.salvar(paciente);
    }
}

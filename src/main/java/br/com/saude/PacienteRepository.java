package br.com.saude;

public interface PacienteRepository { boolean existe(String prontuario); void salvar(Paciente paciente); }

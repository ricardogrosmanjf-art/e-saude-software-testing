package br.com.saude;

public interface ITriagemClinica {
    PrioridadeAtendimento classificar(Paciente paciente);
}

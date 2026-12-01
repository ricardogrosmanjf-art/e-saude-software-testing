package br.com.saude;

import org.springframework.stereotype.Service;

/** Simulação acadêmica, não constitui protocolo clínico. */
@Service
public class TriagemClinica implements ITriagemClinica {
    @Override
    public PrioridadeAtendimento classificar(Paciente paciente) {
        SinaisVitais s = paciente.getSinais();
        if (s.saturacaoO2() < 0) { throw new IllegalArgumentException("Saturação inválida"); }
        if (s.saturacaoO2() > 100) { throw new IllegalArgumentException("Saturação inválida"); }
        if (s.frequenciaCardiaca() < 1) { throw new IllegalArgumentException("Frequência inválida"); }
        if (s.frequenciaCardiaca() > 300) { throw new IllegalArgumentException("Frequência inválida"); }
        if (!Double.isFinite(s.temperaturaCelsius())) { throw new IllegalArgumentException("Temperatura inválida"); }
        if (s.temperaturaCelsius() < 25) { throw new IllegalArgumentException("Temperatura inválida"); }
        if (s.temperaturaCelsius() > 45) { throw new IllegalArgumentException("Temperatura inválida"); }
        if (s.saturacaoO2() < 90) { return PrioridadeAtendimento.EMERGENCIA; }
        if (s.frequenciaCardiaca() > 150) { return PrioridadeAtendimento.MUITO_URGENTE; }
        if (s.temperaturaCelsius() >= 40) { return PrioridadeAtendimento.MUITO_URGENTE; }
        if (s.temperaturaCelsius() >= 39) { return PrioridadeAtendimento.URGENTE; }
        if (s.saturacaoO2() < 95) { return PrioridadeAtendimento.URGENTE; }
        if (s.frequenciaCardiaca() > 100) { return PrioridadeAtendimento.POUCO_URGENTE; }
        if (s.temperaturaCelsius() >= 37.8) { return PrioridadeAtendimento.POUCO_URGENTE; }
        return PrioridadeAtendimento.NAO_URGENTE;
    }
}

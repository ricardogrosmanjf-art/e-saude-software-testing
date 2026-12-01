package br.com.saude;

import java.time.LocalDateTime;
import java.time.LocalTime;
public record Agendamento(Paciente paciente, Medico medico, UnidadeSaude unidade,
                          LocalDateTime inicio, int duracao) {
    public void validarAgendamento(LocalDateTime agora, boolean ocupado) {
        if (paciente == null) { throw new IllegalArgumentException("Paciente obrigatório"); }
        if (medico == null) { throw new IllegalArgumentException("Médico obrigatório"); }
        if (unidade == null) { throw new IllegalArgumentException("Unidade obrigatória"); }
        if (!unidade.ativa()) { throw new IllegalArgumentException("Unidade inativa"); }
        if (inicio == null) { throw new IllegalArgumentException("Data obrigatória"); }
        if (inicio.isBefore(agora)) { throw new IllegalArgumentException("Data passada"); }
        if (inicio.isAfter(agora.plusDays(90))) { throw new IllegalArgumentException("Prazo excedido"); }
        if (duracao < 15) { throw new IllegalArgumentException("Duração mínima: 15"); }
        if (duracao > 60) { throw new IllegalArgumentException("Duração máxima: 60"); }
        if (inicio.toLocalTime().isBefore(LocalTime.of(8, 0))) { throw new IllegalArgumentException("Antes da abertura"); }
        if (inicio.toLocalTime().isAfter(LocalTime.of(18, 0).minusMinutes(duracao))) { throw new IllegalArgumentException("Após fechamento"); }
        if (ocupado) { throw new IllegalArgumentException("Horário ocupado"); }
    }
}

package br.com.saude;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class AgendamentoTest {

    private Paciente paciente;
    private Medico medico;
    private UnidadeSaude unidade;
    private LocalDateTime agora;
    private LocalDateTime inicio;

    @BeforeEach
    void iniciar() {
        paciente = new Paciente("Ana", "P1", 98, 80, 36.5);
        medico = new Medico("Carlos", "CRM-123");
        unidade = new UnidadeSaude("Unidade Central", true);
        agora = LocalDateTime.of(2026, 12, 1, 10, 0);
        inicio = agora.plusDays(1);
    }

    @Test
    void ct43_deveRejeitarDuracao14() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, inicio, 14);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> agendamento.validarAgendamento(agora, false));

        assertEquals("Duração mínima: 15", excecao.getMessage());
    }

    @Test
    void ct44_deveAceitarDuracao15() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, inicio, 15);

        assertDoesNotThrow(
                () -> agendamento.validarAgendamento(agora, false));
    }

    @Test
    void ct45_deveAceitarDuracao16() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, inicio, 16);

        assertDoesNotThrow(
                () -> agendamento.validarAgendamento(agora, false));
    }

    @Test
    void ct46_deveAceitarDuracao59() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, inicio, 59);

        assertDoesNotThrow(
                () -> agendamento.validarAgendamento(agora, false));
    }

    @Test
    void ct47_deveAceitarDuracao60() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, inicio, 60);

        assertDoesNotThrow(
                () -> agendamento.validarAgendamento(agora, false));
    }

    @Test
    void ct48_deveRejeitarDuracao61() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, inicio, 61);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> agendamento.validarAgendamento(agora, false));

        assertEquals("Duração máxima: 60", excecao.getMessage());
    }

    @Test
    void ct49_deveRejeitarDataPassada() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, agora.minusMinutes(1), 30);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> agendamento.validarAgendamento(agora, false));

        assertEquals("Data passada", excecao.getMessage());
    }

    @Test
    void ct50_deveAceitarDataIgualAgora() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, agora, 30);

        assertDoesNotThrow(
                () -> agendamento.validarAgendamento(agora, false));
    }

    @Test
    void ct51_deveAceitarDataAposAgora() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, agora.plusMinutes(1), 30);

        assertDoesNotThrow(
                () -> agendamento.validarAgendamento(agora, false));
    }

    @Test
    void ct52_deveAceitarAntesPrazoMaximo() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, agora.plusDays(90).minusMinutes(1), 30);

        assertDoesNotThrow(
                () -> agendamento.validarAgendamento(agora, false));
    }

    @Test
    void ct53_deveAceitarPrazoMaximo() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, agora.plusDays(90), 30);

        assertDoesNotThrow(
                () -> agendamento.validarAgendamento(agora, false));
    }

    @Test
    void ct54_deveRejeitarPrazoExcedido() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, agora.plusDays(90).plusMinutes(1), 30);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> agendamento.validarAgendamento(agora, false));

        assertEquals("Prazo excedido", excecao.getMessage());
    }

    @Test
    void ct55_deveRejeitarAntesAbertura() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, inicio.withHour(7).withMinute(59), 30);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> agendamento.validarAgendamento(agora, false));

        assertEquals("Antes da abertura", excecao.getMessage());
    }

    @Test
    void ct56_deveAceitarNaAbertura() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, inicio.withHour(8), 30);

        assertDoesNotThrow(
                () -> agendamento.validarAgendamento(agora, false));
    }

    @Test
    void ct57_deveAceitarAposAbertura() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, inicio.withHour(8).withMinute(1), 30);

        assertDoesNotThrow(
                () -> agendamento.validarAgendamento(agora, false));
    }

    @Test
    void ct58_deveAceitarAntesLimiteFechamento() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, inicio.withHour(17).withMinute(29), 30);

        assertDoesNotThrow(
                () -> agendamento.validarAgendamento(agora, false));
    }

    @Test
    void ct59_deveAceitarNoLimiteFechamento() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, inicio.withHour(17).withMinute(30), 30);

        assertDoesNotThrow(
                () -> agendamento.validarAgendamento(agora, false));
    }

    @Test
    void ct60_deveRejeitarAposLimiteFechamento() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, inicio.withHour(17).withMinute(31), 30);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> agendamento.validarAgendamento(agora, false));

        assertEquals("Após fechamento", excecao.getMessage());
    }

    @Test
    void ct61_deveRejeitarPacienteNulo() {
        Agendamento agendamento = new Agendamento(
                null, medico, unidade, inicio, 30);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> agendamento.validarAgendamento(agora, false));

        assertEquals("Paciente obrigatório", excecao.getMessage());
    }

    @Test
    void ct62_deveRejeitarMedicoNulo() {
        Agendamento agendamento = new Agendamento(
                paciente, null, unidade, inicio, 30);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> agendamento.validarAgendamento(agora, false));

        assertEquals("Médico obrigatório", excecao.getMessage());
    }

    @Test
    void ct63_deveRejeitarUnidadeNula() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, null, inicio, 30);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> agendamento.validarAgendamento(agora, false));

        assertEquals("Unidade obrigatória", excecao.getMessage());
    }

    @Test
    void ct64_deveRejeitarUnidadeInativa() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, new UnidadeSaude("Unidade Central", false), inicio, 30);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> agendamento.validarAgendamento(agora, false));

        assertEquals("Unidade inativa", excecao.getMessage());
    }

    @Test
    void ct65_deveRejeitarInicioNulo() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, null, 30);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> agendamento.validarAgendamento(agora, false));

        assertEquals("Data obrigatória", excecao.getMessage());
    }

    @Test
    void ct66_deveRejeitarHorarioOcupado() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, inicio, 30);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> agendamento.validarAgendamento(agora, true));

        assertEquals("Horário ocupado", excecao.getMessage());
    }

    @Test
    void ct67_deveAceitarParametrosValidos() {
        Agendamento agendamento = new Agendamento(
                paciente, medico, unidade, inicio, 30);

        assertDoesNotThrow(
                () -> agendamento.validarAgendamento(agora, false));
    }
}

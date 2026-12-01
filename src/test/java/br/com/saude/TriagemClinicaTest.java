package br.com.saude;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static br.com.saude.PrioridadeAtendimento.*;

class TriagemClinicaTest {

    private TriagemClinica triagem;

    @BeforeEach
    void iniciar() {
        triagem = new TriagemClinica();
    }

    @Test
    void ct01_deveRejeitarSaturacaoNegativo1() {
        Paciente paciente = new Paciente(
                "Ana", "P1", -1, 80, 36.5);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> triagem.classificar(paciente));

        assertEquals("Saturação inválida", excecao.getMessage());
    }

    @Test
    void ct12_deveRejeitarSaturacao101() {
        Paciente paciente = new Paciente(
                "Ana", "P1", 101, 80, 36.5);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> triagem.classificar(paciente));

        assertEquals("Saturação inválida", excecao.getMessage());
    }

    @Test
    void ct13_deveRejeitarFrequencia0() {
        Paciente paciente = new Paciente(
                "Ana", "P1", 98, 0, 36.5);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> triagem.classificar(paciente));

        assertEquals("Frequência inválida", excecao.getMessage());
    }

    @Test
    void ct24_deveRejeitarFrequencia301() {
        Paciente paciente = new Paciente(
                "Ana", "P1", 98, 301, 36.5);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> triagem.classificar(paciente));

        assertEquals("Frequência inválida", excecao.getMessage());
    }

    @Test
    void ct40_deveRejeitarTemperaturaNaN() {
        Paciente paciente = new Paciente(
                "Ana", "P1", 98, 80, Double.NaN);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> triagem.classificar(paciente));

        assertEquals("Temperatura inválida", excecao.getMessage());
    }

    @Test
    void ct25_deveRejeitarTemperatura24Ponto9() {
        Paciente paciente = new Paciente(
                "Ana", "P1", 98, 80, 24.9);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> triagem.classificar(paciente));

        assertEquals("Temperatura inválida", excecao.getMessage());
    }

    @Test
    void ct39_deveRejeitarTemperatura45Ponto1() {
        Paciente paciente = new Paciente(
                "Ana", "P1", 98, 80, 45.1);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> triagem.classificar(paciente));

        assertEquals("Temperatura inválida", excecao.getMessage());
    }

    @Test
    void ct04_deveClassificarSaturacao89() {
        Paciente paciente = new Paciente(
                "Ana", "P1", 89, 80, 36.5);

        PrioridadeAtendimento resultado =
                triagem.classificar(paciente);

        assertEquals(EMERGENCIA, resultado);
    }

    @Test
    void ct21_deveClassificarFrequencia151() {
        Paciente paciente = new Paciente(
                "Ana", "P1", 98, 151, 36.5);

        PrioridadeAtendimento resultado =
                triagem.classificar(paciente);

        assertEquals(MUITO_URGENTE, resultado);
    }

    @Test
    void ct35_deveClassificarTemperatura40Ponto0() {
        Paciente paciente = new Paciente(
                "Ana", "P1", 98, 80, 40.0);

        PrioridadeAtendimento resultado =
                triagem.classificar(paciente);

        assertEquals(MUITO_URGENTE, resultado);
    }

    @Test
    void ct32_deveClassificarTemperatura39Ponto0() {
        Paciente paciente = new Paciente(
                "Ana", "P1", 98, 80, 39.0);

        PrioridadeAtendimento resultado =
                triagem.classificar(paciente);

        assertEquals(URGENTE, resultado);
    }

    @Test
    void ct05_deveClassificarSaturacao90() {
        Paciente paciente = new Paciente(
                "Ana", "P1", 90, 80, 36.5);

        PrioridadeAtendimento resultado =
                triagem.classificar(paciente);

        assertEquals(URGENTE, resultado);
    }

    @Test
    void ct18_deveClassificarFrequencia101() {
        Paciente paciente = new Paciente(
                "Ana", "P1", 98, 101, 36.5);

        PrioridadeAtendimento resultado =
                triagem.classificar(paciente);

        assertEquals(POUCO_URGENTE, resultado);
    }

    @Test
    void ct29_deveClassificarTemperatura37Ponto8() {
        Paciente paciente = new Paciente(
                "Ana", "P1", 98, 80, 37.8);

        PrioridadeAtendimento resultado =
                triagem.classificar(paciente);

        assertEquals(POUCO_URGENTE, resultado);
    }

    @Test
    void ct08_deveClassificarSaturacao95() {
        Paciente paciente = new Paciente(
                "Ana", "P1", 95, 80, 36.5);

        PrioridadeAtendimento resultado =
                triagem.classificar(paciente);

        assertEquals(NAO_URGENTE, resultado);
    }
}
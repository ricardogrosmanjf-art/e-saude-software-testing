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
        Paciente paciente = new Paciente("Ana", "P1", -1, 80, 36.5);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> triagem.classificar(paciente));

        assertEquals("Saturação inválida", excecao.getMessage());
    }

    @Test
    void ct02_deveClassificarSaturacao0() {
        Paciente paciente = new Paciente("Ana", "P1", 0, 80, 36.5);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(EMERGENCIA, resultado);
    }

    @Test
    void ct03_deveClassificarSaturacao1() {
        Paciente paciente = new Paciente("Ana", "P1", 1, 80, 36.5);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(EMERGENCIA, resultado);
    }

    @Test
    void ct04_deveClassificarSaturacao89() {
        Paciente paciente = new Paciente("Ana", "P1", 89, 80, 36.5);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(EMERGENCIA, resultado);
    }

    @Test
    void ct05_deveClassificarSaturacao90() {
        Paciente paciente = new Paciente("Ana", "P1", 90, 80, 36.5);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(URGENTE, resultado);
    }

    @Test
    void ct06_deveClassificarSaturacao91() {
        Paciente paciente = new Paciente("Ana", "P1", 91, 80, 36.5);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(URGENTE, resultado);
    }

    @Test
    void ct07_deveClassificarSaturacao94() {
        Paciente paciente = new Paciente("Ana", "P1", 94, 80, 36.5);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(URGENTE, resultado);
    }

    @Test
    void ct08_deveClassificarSaturacao95() {
        Paciente paciente = new Paciente("Ana", "P1", 95, 80, 36.5);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(NAO_URGENTE, resultado);
    }

    @Test
    void ct09_deveClassificarSaturacao96() {
        Paciente paciente = new Paciente("Ana", "P1", 96, 80, 36.5);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(NAO_URGENTE, resultado);
    }

    @Test
    void ct10_deveClassificarSaturacao99() {
        Paciente paciente = new Paciente("Ana", "P1", 99, 80, 36.5);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(NAO_URGENTE, resultado);
    }

    @Test
    void ct11_deveClassificarSaturacao100() {
        Paciente paciente = new Paciente("Ana", "P1", 100, 80, 36.5);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(NAO_URGENTE, resultado);
    }

    @Test
    void ct12_deveRejeitarSaturacao101() {
        Paciente paciente = new Paciente("Ana", "P1", 101, 80, 36.5);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> triagem.classificar(paciente));

        assertEquals("Saturação inválida", excecao.getMessage());
    }

    @Test
    void ct13_deveRejeitarFrequencia0() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 0, 36.5);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> triagem.classificar(paciente));

        assertEquals("Frequência inválida", excecao.getMessage());
    }

    @Test
    void ct14_deveClassificarFrequencia1() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 1, 36.5);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(NAO_URGENTE, resultado);
    }

    @Test
    void ct15_deveClassificarFrequencia2() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 2, 36.5);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(NAO_URGENTE, resultado);
    }

    @Test
    void ct16_deveClassificarFrequencia99() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 99, 36.5);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(NAO_URGENTE, resultado);
    }

    @Test
    void ct17_deveClassificarFrequencia100() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 100, 36.5);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(NAO_URGENTE, resultado);
    }

    @Test
    void ct18_deveClassificarFrequencia101() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 101, 36.5);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(POUCO_URGENTE, resultado);
    }

    @Test
    void ct19_deveClassificarFrequencia149() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 149, 36.5);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(POUCO_URGENTE, resultado);
    }

    @Test
    void ct20_deveClassificarFrequencia150() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 150, 36.5);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(POUCO_URGENTE, resultado);
    }

    @Test
    void ct21_deveClassificarFrequencia151() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 151, 36.5);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(MUITO_URGENTE, resultado);
    }

    @Test
    void ct22_deveClassificarFrequencia299() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 299, 36.5);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(MUITO_URGENTE, resultado);
    }

    @Test
    void ct23_deveClassificarFrequencia300() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 300, 36.5);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(MUITO_URGENTE, resultado);
    }

    @Test
    void ct24_deveRejeitarFrequencia301() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 301, 36.5);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> triagem.classificar(paciente));

        assertEquals("Frequência inválida", excecao.getMessage());
    }

    @Test
    void ct25_deveRejeitarTemperatura24Ponto9() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 80, 24.9);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> triagem.classificar(paciente));

        assertEquals("Temperatura inválida", excecao.getMessage());
    }

    @Test
    void ct26_deveClassificarTemperatura25Ponto0() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 80, 25.0);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(NAO_URGENTE, resultado);
    }

    @Test
    void ct27_deveClassificarTemperatura25Ponto1() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 80, 25.1);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(NAO_URGENTE, resultado);
    }

    @Test
    void ct28_deveClassificarTemperatura37Ponto7() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 80, 37.7);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(NAO_URGENTE, resultado);
    }

    @Test
    void ct29_deveClassificarTemperatura37Ponto8() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 80, 37.8);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(POUCO_URGENTE, resultado);
    }

    @Test
    void ct30_deveClassificarTemperatura37Ponto9() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 80, 37.9);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(POUCO_URGENTE, resultado);
    }

    @Test
    void ct31_deveClassificarTemperatura38Ponto9() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 80, 38.9);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(POUCO_URGENTE, resultado);
    }

    @Test
    void ct32_deveClassificarTemperatura39Ponto0() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 80, 39.0);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(URGENTE, resultado);
    }

    @Test
    void ct33_deveClassificarTemperatura39Ponto1() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 80, 39.1);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(URGENTE, resultado);
    }

    @Test
    void ct34_deveClassificarTemperatura39Ponto9() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 80, 39.9);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(URGENTE, resultado);
    }

    @Test
    void ct35_deveClassificarTemperatura40Ponto0() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 80, 40.0);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(MUITO_URGENTE, resultado);
    }

    @Test
    void ct36_deveClassificarTemperatura40Ponto1() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 80, 40.1);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(MUITO_URGENTE, resultado);
    }

    @Test
    void ct37_deveClassificarTemperatura44Ponto9() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 80, 44.9);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(MUITO_URGENTE, resultado);
    }

    @Test
    void ct38_deveClassificarTemperatura45Ponto0() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 80, 45.0);

        PrioridadeAtendimento resultado = triagem.classificar(paciente);

        assertEquals(MUITO_URGENTE, resultado);
    }

    @Test
    void ct39_deveRejeitarTemperatura45Ponto1() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 80, 45.1);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> triagem.classificar(paciente));

        assertEquals("Temperatura inválida", excecao.getMessage());
    }

    @Test
    void ct40_deveRejeitarTemperaturaNaN() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 80, Double.NaN);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> triagem.classificar(paciente));

        assertEquals("Temperatura inválida", excecao.getMessage());
    }

    @Test
    void ct41_deveRejeitarTemperaturaPOSITIVEINFINITY() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 80, Double.POSITIVE_INFINITY);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> triagem.classificar(paciente));

        assertEquals("Temperatura inválida", excecao.getMessage());
    }

    @Test
    void ct42_deveRejeitarTemperaturaNEGATIVEINFINITY() {
        Paciente paciente = new Paciente("Ana", "P1", 98, 80, Double.NEGATIVE_INFINITY);

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> triagem.classificar(paciente));

        assertEquals("Temperatura inválida", excecao.getMessage());
    }
}

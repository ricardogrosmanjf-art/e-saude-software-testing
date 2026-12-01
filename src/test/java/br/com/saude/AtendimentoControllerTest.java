package br.com.saude;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import java.util.Map;

import static org.easymock.EasyMock.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AtendimentoControllerTest {
    private ITriagemClinica triagem;
    private PacienteRepository repositorio;
    private AtendimentoController controller;

    @BeforeEach
    void iniciar() {
        triagem = createMock(ITriagemClinica.class);
        repositorio = createMock(PacienteRepository.class);
        controller = new AtendimentoController(repositorio, triagem);
    }

    @Test
    void classificarPacienteEmergencia() {
        AtendimentoController.Entrada entrada =
                new AtendimentoController.Entrada("Ana", "TM-01", 85, 80, 36.5);
        expect(triagem.classificar(isA(Paciente.class)))
                .andReturn(PrioridadeAtendimento.EMERGENCIA);
        replay(triagem, repositorio);

        Map<String, String> resultado = controller.classificar(entrada);

        assertEquals(Map.of("resultado", "EMERGENCIA"), resultado);
    }

    @Test
    void classificarPacienteNaoUrgente() {
        AtendimentoController.Entrada entrada =
                new AtendimentoController.Entrada("Ana", "TM-02", 98, 80, 36.5);
        expect(triagem.classificar(isA(Paciente.class)))
                .andReturn(PrioridadeAtendimento.NAO_URGENTE);
        replay(triagem, repositorio);

        Map<String, String> resultado = controller.classificar(entrada);

        assertEquals(Map.of("resultado", "NAO_URGENTE"), resultado);
    }

    @Test
    void classificarPacienteUrgente() {
        AtendimentoController.Entrada entrada =
                new AtendimentoController.Entrada("Ana", "TM-03", 93, 80, 36.5);
        expect(triagem.classificar(isA(Paciente.class)))
                .andReturn(PrioridadeAtendimento.URGENTE);
        replay(triagem, repositorio);

        Map<String, String> resultado = controller.classificar(entrada);

        assertEquals(Map.of("resultado", "URGENTE"), resultado);
    }

    @Test
    void rejeitarSinaisVitaisInvalidos() {
        AtendimentoController.Entrada entrada =
                new AtendimentoController.Entrada("Ana", "TM-04", 101, 80, 36.5);
        expect(triagem.classificar(isA(Paciente.class)))
                .andThrow(new IllegalArgumentException("Saturação inválida"));
        replay(triagem, repositorio);

        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
                () -> controller.classificar(entrada));
        ResponseEntity<Map<String, String>> resposta = controller.erro(erro);

        assertEquals("Saturação inválida", erro.getMessage());
        assertEquals(400, resposta.getStatusCode().value());
        assertEquals(Map.of("resultado", "Saturação inválida"), resposta.getBody());
    }
}

package br.com.saude;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.Map;
@RestController
@RequestMapping("/api")
public class AtendimentoController {
    private final CadastroPaciente cadastro;
    private final ITriagemClinica triagem;
    public AtendimentoController(PacienteRepository repositorio, ITriagemClinica triagem) {
        this.cadastro = new CadastroPaciente(repositorio);
        this.triagem = triagem;
    }
    public record Entrada(String nome, String prontuario, int saturacao, int frequencia, double temperatura) {}
    @PostMapping("/pacientes")
    public Map<String, String> cadastrar(@RequestBody Entrada e) {
        cadastro.cadastrar(new Paciente(e.nome(), e.prontuario(), e.saturacao(), e.frequencia(), e.temperatura()));
        return Map.of("resultado", "Cadastro realizado");
    }
    @PostMapping("/triagem")
    public Map<String, String> classificar(@RequestBody Entrada e) {
        return Map.of("resultado", triagem.classificar(new Paciente(e.nome(), e.prontuario(), e.saturacao(), e.frequencia(), e.temperatura())).name());
    }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String,String>> erro(IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(Map.of("resultado", e.getMessage()));
    }
}

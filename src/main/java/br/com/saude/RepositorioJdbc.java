package br.com.saude;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
@Repository
public class RepositorioJdbc implements PacienteRepository {
    private final JdbcTemplate jdbc;
    public RepositorioJdbc(JdbcTemplate jdbc) { this.jdbc = jdbc; }
    public boolean existe(String prontuario) {
        return jdbc.queryForObject("select count(*) from paciente where prontuario = ?", Integer.class, prontuario) > 0;
    }
    public void salvar(Paciente p) {
        jdbc.update("insert into paciente values (?, ?)", p.getProntuario(), p.getNome());
    }
}

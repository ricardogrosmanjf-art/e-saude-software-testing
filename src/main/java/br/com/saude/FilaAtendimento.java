package br.com.saude;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
public class FilaAtendimento {
    private final List<Atendimento> atendimentos = new ArrayList<>();
    public void adicionar(Atendimento atendimento) { atendimentos.add(atendimento); }
    public List<Atendimento> listar() {
        return atendimentos.stream().sorted(Comparator.comparing(Atendimento::prioridade)).toList();
    }
}

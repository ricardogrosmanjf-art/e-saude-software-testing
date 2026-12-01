# Changelog

Registro da evolução do projeto e-Saúde.

## [2.1.1] - 2026-12-01

### Alterado

- Adequação dos testes unitários à complexidade ciclomática de McCabe.
- Redução dos testes de triagem clínica de 42 para 15.
- Redução dos testes de agendamento de 25 para 13.
- Seleção de valores limítrofes representativos.
- Atualização da documentação técnica e acadêmica.
- Atualização do README.md.

### Preservado

- Regras de negócio da aplicação.
- Arquitetura e injeção de dependências.
- Seis testes funcionais com Selenium.
- Quatro testes com EasyMock.
- Modelagem UML.
- Métricas CK e Lorenz & Kidd.
- Grafos de fluxo de controle.
- Planejamento da ordem de integração.

### Resultados da revisão

| Classe de teste | McCabe | Testes |
|---|---:|---:|
| TriagemClinicaTest | 15 | 15 |
| AgendamentoTest | 13 | 13 |
| CadastroPacienteFuncionalTest | - | 6 |
| AtendimentoControllerTest | - | 4 |
| Total | - | 38 |

- Total de testes dos métodos críticos: 28.
- Total de testes automatizados: 38.
- Redução dos testes dos métodos críticos: 58,2%.
- Meta de cobertura de linhas e ramificações: 100%.

A suíte revisada prioriza os caminhos independentes,
conforme a complexidade ciclomática de McCabe.

A aprovação e a cobertura da suíte revisada devem
ser confirmadas por uma nova execução dos testes.

## [2.1.0] - 2026-12-01

### Adicionado

- Interface ITriagemClinica.
- Injeção de dependências.
- Quatro testes com EasyMock.
- Planejamento da ordem de integração.
- Documentação técnica.

### Alterado

- Desacoplamento do AtendimentoController.
- Atualização do diagrama UML.
- README profissional.

### Validado

- 42 testes de triagem clínica.
- 25 testes de agendamento.
- 6 testes funcionais com Selenium.
- 4 testes com EasyMock.
- Total de 77 testes aprovados.
- 100% de cobertura dos métodos críticos selecionados.

## [2.0.0]

### Adicionado

- Aplicação web com Spring Boot.
- Cadastro e triagem de pacientes.
- Persistência com JDBC e H2.
- Modelagem UML.
- Métricas CK e Lorenz & Kidd.
- Complexidade ciclomática de McCabe.
- Grafos de fluxo de controle.
- Análise de Valor Limite.
- Testes unitários e funcionais.

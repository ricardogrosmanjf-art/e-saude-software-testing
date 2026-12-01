# 🏥 e-Saúde | Software Testing

**Engenharia de Software · Arquitetura · Qualidade e Automação de Testes**

![Java](https://img.shields.io/badge/Java-17-orange) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.0-6DB33F) ![JUnit](https://img.shields.io/badge/JUnit-5-25A162) ![EasyMock](https://img.shields.io/badge/EasyMock-5.2.0-blue) ![Selenium](https://img.shields.io/badge/Selenium-4.21.0-43B02A) ![JaCoCo](https://img.shields.io/badge/JaCoCo-0.8.12-red) ![Maven](https://img.shields.io/badge/Maven-Build-C71A36)

## Sobre o projeto

Aplicação web acadêmica desenvolvida para a disciplina de Teste de Software do curso de Engenharia de Software da UniAcademia, sob orientação do professor Marco Antônio Araújo, em 2026.

O projeto demonstra a aplicação prática de métricas de software, análise estrutural, testes automatizados e refatoração orientada à testabilidade em um sistema de cadastro e triagem de pacientes.

## Resultados da validação acadêmica

| Indicador | Resultado |
|---|---:|
| Testes de unidade das regras de negócio | 67 |
| Testes funcionais com Selenium | 6 |
| Testes de isolamento com EasyMock | 4 |
| Total de testes aprovados | **77** |
| Cobertura de linhas e decisões dos métodos críticos selecionados | **100%** |
| Tipos de domínio | 12 |
| Tipos considerados no planejamento de integração após refatoração | 20 |

Os resultados correspondem às execuções realizadas no ambiente acadêmico, com OpenJDK 24. A cobertura indicada refere-se aos métodos críticos selecionados, não ao sistema inteiro. O planejamento de integração não equivale à execução de testes de integração.

## Funcionalidades

- Cadastro de pacientes e validação de prontuários duplicados.
- Triagem por sinais vitais e classificação de prioridade.
- Regras de validação de agendamentos.
- Representação de fila de atendimento, prontuário e profissionais de saúde no domínio.

Cadastro e triagem estão disponíveis na interface web. As demais funcionalidades permanecem representadas no domínio.

## Arquitetura

```mermaid
flowchart TD
    Web[Interface web] --> Controller[AtendimentoController]
    Controller --> Cadastro[CadastroPaciente]
    Controller --> IT[ITriagemClinica]
    Triagem[TriagemClinica] -. implementa .-> IT
    Cadastro --> Repo[PacienteRepository]
    JDBC[RepositorioJdbc] -. implementa .-> Repo
    JDBC --> H2[(H2)]
```

A versão refatorada utiliza injeção de dependências por construtor e a interface `ITriagemClinica`, permitindo testar o controlador isoladamente com EasyMock.

## Métricas e estratégia de testes

Foram aplicadas métricas CK e Lorenz & Kidd, complexidade ciclomática de McCabe, análise de valor limite, grafos de fluxo de controle, testes de regressão e planejamento de integração.

| Método crítico | McCabe | Casos de teste |
|---|---:|---:|
| `TriagemClinica.classificar()` | 15 | 42 |
| `Agendamento.validarAgendamento()` | 13 | 25 |

### Diagramas

- [Diagrama de classes UML](Diagramas/Diagrama.puml)
- [Grafo de fluxo de controle — Triagem](Diagramas/Grafo1TriagemClinica_classificar.puml)
- [Grafo de fluxo de controle — Agendamento](Diagramas/Grafo2Agendamento_validarAgendamento.puml)

Os arquivos podem ser visualizados com PlantUML.

## Como executar

Pré-requisitos: JDK, Maven e, para os testes funcionais, Google Chrome com driver compatível. O projeto utiliza Java 17 como alvo de compilação e foi validado academicamente com OpenJDK 24.

```bash
git clone https://github.com/RicardoGrosman/e-saude-software-testing.git
cd e-saude-software-testing
mvn spring-boot:run
```

Acesse http://localhost:8080.

### Testes unitários e com mocks

```bash
mvn clean verify "-Dtest=TriagemClinicaTest,AgendamentoTest,AtendimentoControllerTest"
```

Relatório JaCoCo: `target/site/jacoco/index.html`.

### Testes funcionais

Com a aplicação em execução na porta 8080, abra outro terminal:

```bash
mvn test "-Dtest=CadastroPacienteFuncionalTest"
```

No modo demonstração, as janelas do Chrome permanecem abertas e devem ser fechadas manualmente.

## Estrutura do projeto

```text
Diagramas/     Diagramas UML e grafos de McCabe
src/main/     Código-fonte e recursos da aplicação
src/test/     Testes automatizados
pom.xml       Configuração Maven
```

## Evolução arquitetural

A versão acadêmica 2.1 introduz a interface `ITriagemClinica`, a implementação gerenciada pelo Spring e a injeção dessa dependência no controlador. Foram adicionados quatro testes com EasyMock, preservando as regras de negócio e os testes anteriores. A versão Maven permanece 2.0.0.

## Aviso

Projeto exclusivamente educacional. As regras de triagem não constituem protocolo clínico validado. Não utilize dados reais de pacientes. O banco H2 em memória perde seus dados ao reiniciar a aplicação.

## Autor

**Ricardo de Oliveira Grosman** — Engenharia de Software, UniAcademia.

[GitHub](https://github.com/RicardoGrosman) · [LinkedIn](https://www.linkedin.com/in/ricardo-grosman/)

Desenvolvido com apoio do ChatGPT, da OpenAI, como ferramenta auxiliar de aprendizado, revisão e documentação, com validação acadêmica pelo autor.

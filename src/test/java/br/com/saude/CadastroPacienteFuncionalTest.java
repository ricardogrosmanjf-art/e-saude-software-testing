package br.com.saude;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.UUID;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CadastroPacienteFuncionalTest {

    private static final boolean MODO_DEMONSTRACAO = true;

    private WebDriver navegador;
    private WebDriverWait espera;

    @BeforeEach
    void iniciar() {
        ChromeOptions opcoes = new ChromeOptions();
        opcoes.setExperimentalOption("detach", MODO_DEMONSTRACAO);
        opcoes.addArguments("--start-maximized");

        navegador = new ChromeDriver(opcoes);
        espera = new WebDriverWait(navegador, Duration.ofSeconds(10));
        navegador.get("http://localhost:8080");
    }

    @AfterEach
    void finalizar() {
        if (!MODO_DEMONSTRACAO && navegador != null) {
            navegador.quit();
        }
    }

    private String gerarProntuario() {
        return UUID.randomUUID().toString();
    }

    private void preencherCampo(String id, String valor) {
        WebElement campo = navegador.findElement(By.id(id));
        campo.clear();
        campo.sendKeys(valor);
    }

    private String cadastrar(String nome, String prontuario) {
        navegador.get("http://localhost:8080");
        preencherCampo("nome", nome);
        preencherCampo("prontuario", prontuario);
        preencherCampo("saturacao", "98");
        preencherCampo("frequencia", "80");
        preencherCampo("temperatura", "36.5");
        By seletorBotao = By.cssSelector("button[onclick=\"enviar('pacientes')\"]");
        WebElement botao = espera.until(
                ExpectedConditions.elementToBeClickable(seletorBotao));

        ((JavascriptExecutor) navegador).executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});",
                botao);

        espera.ignoring(ElementClickInterceptedException.class).until(driver -> {
            driver.findElement(seletorBotao).click();
            return true;
        });
        espera.until(ExpectedConditions.textMatches(By.id("resultado"), Pattern.compile(".+")));
        return navegador.findElement(By.id("resultado")).getText();
    }

    @Test
    void cadastrarPacienteComDadosValidos() {
        String prontuario = gerarProntuario();

        String resultado = cadastrar("Ana", prontuario);

        assertEquals("Cadastro realizado", resultado);
    }

    @Test
    void rejeitarCadastroComNomeVazio() {
        String prontuario = gerarProntuario();

        String resultado = cadastrar("", prontuario);

        assertEquals("Nome obrigatório", resultado);
    }

    @Test
    void rejeitarCadastroComProntuarioVazio() {
        String nome = "Ana";

        String resultado = cadastrar(nome, "");

        assertEquals("Prontuário obrigatório", resultado);
    }

    @Test
    void rejeitarCadastroComProntuarioDuplicado() {
        String prontuario = gerarProntuario();
        assertEquals("Cadastro realizado", cadastrar("Ana", prontuario));

        String resultado = cadastrar("Carlos", prontuario);

        assertEquals("Prontuário duplicado", resultado);
    }

    @Test
    void cadastrarDoisPacientesComProntuariosDistintos() {
        String primeiroProntuario = gerarProntuario();
        String segundoProntuario = gerarProntuario();

        String primeiroResultado = cadastrar("Ana", primeiroProntuario);
        String segundoResultado = cadastrar("Carlos", segundoProntuario);

        assertEquals("Cadastro realizado", primeiroResultado);
        assertEquals("Cadastro realizado", segundoResultado);
    }

    @Test
    void rejeitarCadastroComNomeContendoApenasEspacos() {
        String prontuario = gerarProntuario();

        String resultado = cadastrar("   ", prontuario);

        assertEquals("Nome obrigatório", resultado);
    }
}

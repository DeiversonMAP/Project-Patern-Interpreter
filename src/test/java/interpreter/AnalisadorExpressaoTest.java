package interpreter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AnalisadorExpressaoTest {

    private AnalisadorExpressao analisador;
    private Contexto contexto;

    @BeforeEach
    void montarAnalisador() {
        analisador = new AnalisadorExpressao();
        contexto = new Contexto();
        contexto.definir("gramas", 100);
        contexto.definir("horas", 3);
    }

    private double calcular(String formula) {
        return analisador.analisar(formula).interpretar(contexto);
    }

    @Test
    void deveInterpretarNumeroSimples() {
        assertEquals(42.0, calcular("42"), 0.001);
    }

    @Test
    void deveInterpretarDecimal() {
        assertEquals(0.5, calcular("0.5"), 0.001);
    }

    @Test
    void deveRespeitarPrecedenciaDaMultiplicacao() {
        assertEquals(14.0, calcular("2 + 3 * 4"), 0.001);
    }

    @Test
    void deveRespeitarParenteses() {
        assertEquals(20.0, calcular("(2 + 3) * 4"), 0.001);
    }

    @Test
    void deveAvaliarSubtracaoDaEsquerdaParaADireita() {
        assertEquals(3.0, calcular("10 - 5 - 2"), 0.001);
    }

    @Test
    void deveCalcularAFormulaDeOrcamento() {
        // 100 * 0.5 + 3 * 2 + 5 = 61
        assertEquals(61.0, calcular("gramas * 0.5 + horas * 2 + 5"), 0.001);
    }

    @Test
    void deveIgnorarEspacos() {
        assertEquals(61.0, calcular("  gramas*0.5+horas*2+5 "), 0.001);
    }

    @Test
    void mesmaFormulaDeveDarResultadosDiferentesComContextosDiferentes() {
        Expressao formula = analisador.analisar("gramas * 0.5 + 5");

        Contexto outro = new Contexto();
        outro.definir("gramas", 20);

        assertEquals(55.0, formula.interpretar(contexto), 0.001);
        assertEquals(15.0, formula.interpretar(outro), 0.001);
    }

    @Test
    void deveFalharComVariavelNaoDefinidaSoNaInterpretacao() {
        Expressao formula = analisador.analisar("gramas * custo");

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> formula.interpretar(contexto)
        );
        assertEquals("Variavel nao definida: custo", excecao.getMessage());
    }

    @Test
    void deveRecusarParentesesNaoFechado() {
        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> analisador.analisar("(2 + 3")
        );
        assertEquals("Expressao invalida: parenteses nao fechado", excecao.getMessage());
    }

    @Test
    void deveRecusarCaractereInesperado() {
        assertThrows(IllegalArgumentException.class, () -> analisador.analisar("2 $ 3"));
        assertThrows(IllegalArgumentException.class, () -> analisador.analisar("2 3"));
    }

    @Test
    void deveRecusarExpressaoIncompleta() {
        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> analisador.analisar("2 +")
        );
        assertEquals("Expressao invalida: fim inesperado", excecao.getMessage());
    }
}

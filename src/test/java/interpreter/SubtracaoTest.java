package interpreter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SubtracaoTest {

    @Test
    void deveSubtrairADireitaDaEsquerda() {
        Expressao subtracao = new Subtracao(new Numero(10), new Numero(4));

        assertEquals(6.0, subtracao.interpretar(new Contexto()), 0.001);
    }

    @Test
    void devePermitirResultadoNegativo() {
        Expressao subtracao = new Subtracao(new Numero(1), new Numero(4));

        assertEquals(-3.0, subtracao.interpretar(new Contexto()), 0.001);
    }
}

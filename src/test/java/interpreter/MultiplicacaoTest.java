package interpreter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MultiplicacaoTest {

    @Test
    void deveMultiplicarAsDuasExpressoes() {
        Expressao produto = new Multiplicacao(new Numero(3), new Numero(4));

        assertEquals(12.0, produto.interpretar(new Contexto()), 0.001);
    }

    @Test
    void deveComporComOutrasExpressoes() {
        // (2 + 3) * 4
        Expressao produto = new Multiplicacao(new Soma(new Numero(2), new Numero(3)), new Numero(4));

        assertEquals(20.0, produto.interpretar(new Contexto()), 0.001);
    }
}

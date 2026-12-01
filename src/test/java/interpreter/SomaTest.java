package interpreter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SomaTest {

    @Test
    void deveSomarAsDuasExpressoes() {
        Expressao soma = new Soma(new Numero(2), new Numero(3));

        assertEquals(5.0, soma.interpretar(new Contexto()), 0.001);
    }

    @Test
    void deveSomarComVariaveis() {
        Contexto contexto = new Contexto();
        contexto.definir("base", 10);

        assertEquals(15.0, new Soma(new Variavel("base"), new Numero(5)).interpretar(contexto), 0.001);
    }
}

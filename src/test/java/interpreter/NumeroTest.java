package interpreter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NumeroTest {

    @Test
    void deveDevolverOProprioValor() {
        assertEquals(7.5, new Numero(7.5).interpretar(new Contexto()), 0.001);
    }
}

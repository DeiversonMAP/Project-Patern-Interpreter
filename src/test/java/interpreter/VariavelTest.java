package interpreter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VariavelTest {

    @Test
    void deveBuscarOValorNoContexto() {
        Contexto contexto = new Contexto();
        contexto.definir("gramas", 80);

        assertEquals(80.0, new Variavel("gramas").interpretar(contexto), 0.001);
    }

    @Test
    void deveFalharSeAVariavelNaoExiste() {
        assertThrows(IllegalArgumentException.class,
                () -> new Variavel("gramas").interpretar(new Contexto()));
    }
}

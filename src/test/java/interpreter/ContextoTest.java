package interpreter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContextoTest {

    @Test
    void deveGuardarEDevolverVariavel() {
        Contexto contexto = new Contexto();
        contexto.definir("gramas", 120);

        assertEquals(120.0, contexto.obter("gramas"), 0.001);
    }

    @Test
    void deveSobrescreverValor() {
        Contexto contexto = new Contexto();
        contexto.definir("horas", 2);
        contexto.definir("horas", 5);

        assertEquals(5.0, contexto.obter("horas"), 0.001);
    }

    @Test
    void deveLancarExcecaoParaVariavelNaoDefinida() {
        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> new Contexto().obter("gramas")
        );
        assertEquals("Variavel nao definida: gramas", excecao.getMessage());
    }
}

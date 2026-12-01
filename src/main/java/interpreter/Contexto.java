package interpreter;

import java.util.HashMap;
import java.util.Map;

public class Contexto {

    private final Map<String, Double> variaveis = new HashMap<>();

    public void definir(String nome, double valor) {
        variaveis.put(nome, valor);
    }

    public double obter(String nome) {
        Double valor = variaveis.get(nome);
        if (valor == null) {
            throw new IllegalArgumentException("Variavel nao definida: " + nome);
        }
        return valor;
    }
}

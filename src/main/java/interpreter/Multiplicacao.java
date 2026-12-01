package interpreter;

public class Multiplicacao implements Expressao {

    private final Expressao esquerda;
    private final Expressao direita;

    public Multiplicacao(Expressao esquerda, Expressao direita) {
        this.esquerda = esquerda;
        this.direita = direita;
    }

    @Override
    public double interpretar(Contexto contexto) {
        return esquerda.interpretar(contexto) * direita.interpretar(contexto);
    }
}

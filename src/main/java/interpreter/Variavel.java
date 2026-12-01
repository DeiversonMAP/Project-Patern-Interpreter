package interpreter;

public class Variavel implements Expressao {

    private final String nome;

    public Variavel(String nome) {
        this.nome = nome;
    }

    @Override
    public double interpretar(Contexto contexto) {
        return contexto.obter(nome);
    }
}

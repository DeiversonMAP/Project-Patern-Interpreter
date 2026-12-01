package interpreter;

public class AnalisadorExpressao {

    private String texto;
    private int posicao;

    public Expressao analisar(String entrada) {
        this.texto = entrada;
        this.posicao = 0;
        Expressao resultado = lerExpressao();
        pularEspacos();
        if (posicao < texto.length()) {
            throw erro("caractere inesperado '" + texto.charAt(posicao) + "'");
        }
        return resultado;
    }

    private Expressao lerExpressao() {
        Expressao esquerda = lerTermo();
        while (true) {
            pularEspacos();
            if (consumir('+')) {
                esquerda = new Soma(esquerda, lerTermo());
            } else if (consumir('-')) {
                esquerda = new Subtracao(esquerda, lerTermo());
            } else {
                return esquerda;
            }
        }
    }

    private Expressao lerTermo() {
        Expressao esquerda = lerFator();
        while (true) {
            pularEspacos();
            if (consumir('*')) {
                esquerda = new Multiplicacao(esquerda, lerFator());
            } else {
                return esquerda;
            }
        }
    }

    private Expressao lerFator() {
        pularEspacos();
        if (posicao >= texto.length()) {
            throw erro("fim inesperado");
        }
        char atual = texto.charAt(posicao);
        if (consumir('(')) {
            Expressao dentro = lerExpressao();
            pularEspacos();
            if (!consumir(')')) {
                throw erro("parenteses nao fechado");
            }
            return dentro;
        }
        if (Character.isDigit(atual)) {
            return lerNumero();
        }
        if (Character.isLetter(atual) || atual == '_') {
            return lerVariavel();
        }
        throw erro("caractere inesperado '" + atual + "'");
    }

    private Expressao lerNumero() {
        int inicio = posicao;
        while (posicao < texto.length()
                && (Character.isDigit(texto.charAt(posicao)) || texto.charAt(posicao) == '.')) {
            posicao++;
        }
        return new Numero(Double.parseDouble(texto.substring(inicio, posicao)));
    }

    private Expressao lerVariavel() {
        int inicio = posicao;
        while (posicao < texto.length()
                && (Character.isLetterOrDigit(texto.charAt(posicao)) || texto.charAt(posicao) == '_')) {
            posicao++;
        }
        return new Variavel(texto.substring(inicio, posicao));
    }

    private boolean consumir(char esperado) {
        if (posicao < texto.length() && texto.charAt(posicao) == esperado) {
            posicao++;
            return true;
        }
        return false;
    }

    private void pularEspacos() {
        while (posicao < texto.length() && Character.isWhitespace(texto.charAt(posicao))) {
            posicao++;
        }
    }

    private IllegalArgumentException erro(String motivo) {
        return new IllegalArgumentException("Expressao invalida: " + motivo);
    }
}

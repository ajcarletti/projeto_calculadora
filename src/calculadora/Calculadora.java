
package calculadora;

/**
 * Classe responsável por realizar operações matemáticas básicas
 * utilizadas no aplicativo FinançApp.
 *
 * @author Anna
 * @version 1.0
 */
public class Calculadora {

    /**
     * Realiza operações matemáticas entre dois números inteiros.
     *
     * @param a primeiro número inteiro
     * @param b segundo número inteiro
     * @param op operador matemático (+, -, *, /)
     * @return resultado da operação ou zero em caso de erro
     */
    public int calc(int a, int b, String op) {

        if (op == null) {
            System.out.println("Erro: operador não informado.");
            return 0;
        }

        switch (op) {

            case "+":
                return a + b;

            case "-":
                return a - b;

            case "*":
                return a * b;

            case "/":
                if (b == 0) {
                    System.out.println("Erro: divisão por zero.");
                    return 0;
                }
                return a / b;

            default:
                System.out.println("Erro: operação inválida.");
                return 0;
        }
    }
}

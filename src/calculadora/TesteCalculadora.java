
package calculadora;

/**
 * Classe responsável por executar os testes da calculadora.
 *
 * @author Anna
 * @version 1.0
 */
public class TesteCalculadora {

    public static void main(String[] args) {

        Calculadora calculadora = new Calculadora();

        testar("Soma", calculadora.calc(10, 5, "+"), 15);
        testar("Subtração", calculadora.calc(10, 5, "-"), 5);
        testar("Multiplicação", calculadora.calc(10, 5, "*"), 50);
        testar("Divisão", calculadora.calc(10, 5, "/"), 2);
        testar("Divisão por zero", calculadora.calc(10, 0, "/"), 0);
        testar("Operação inválida", calculadora.calc(10, 5, "%"), 0);
    }

    /**
     * Compara o resultado obtido com o resultado esperado.
     *
     * @param operacao nome da operação testada
     * @param obtido resultado retornado pela calculadora
     * @param esperado resultado esperado
     */
    public static void testar(String operacao, int obtido, int esperado) {

        System.out.println("---------------------------");
        System.out.println("Teste: " + operacao);
        System.out.println("Resultado esperado: " + esperado);
        System.out.println("Resultado obtido: " + obtido);

        if (obtido == esperado) {
            System.out.println("Status: APROVADO!");
        } else {
            System.out.println("Status: REPROVADO!");
        }
    }
}

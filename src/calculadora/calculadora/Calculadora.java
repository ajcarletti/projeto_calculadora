package calculadora.calculadora;



public class Calculadora {

  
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

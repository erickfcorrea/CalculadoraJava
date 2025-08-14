import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        double valor1;
        double valor2;
        String operacao;
        boolean continuar;
        try {
            do {
                System.out.println("Digite o primeiro valor: ");
                valor1 = scanner.nextDouble();
                System.out.println("Digite a operação (+, -, *, /): ");
                operacao = scanner.next();
                System.out.println("Digite o segundo valor: ");
                valor2 = scanner.nextDouble();
                System.out.println("Reseultado:" + calculo(valor1, valor2, operacao));
                continuar = verificarNovaOperacao();
            } while (continuar);
        } catch (InputMismatchException ex) {
            System.out.println("Os valores para calculo devem ser numéricos :)");
            System.out.println("Tente novamente!");
        }

    }

    public static boolean verificarNovaOperacao() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Deseja realizar uma nova operação ? (S/N):");

        return !sc.nextLine().toUpperCase(Locale.ROOT).equals("N");
    }

    static double calculo(Double valor1, Double valor2, String operacao) {
        Double resultadoCalculo = 0.0;
        switch (operacao) {
            case "+":
                resultadoCalculo = valor1 + valor2;
                break;
            case "-":
                resultadoCalculo = valor1 - valor2;
                break;
            case "*":
                resultadoCalculo = valor1 * valor2;
                break;
            case "/":
                resultadoCalculo = valor1 / valor2;
                break;
            case "%":
                resultadoCalculo = valor1 % valor2;
                break;
            default:
                System.out.println("Operação inválida :()");
                break;
        }
        return resultadoCalculo;
    }
}

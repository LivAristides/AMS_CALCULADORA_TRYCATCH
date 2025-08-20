import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CalculadoraService calculadora = new CalculadoraService();

        try {
            System.out.println("== CALCULADORA ==");

            System.out.print("Digite o primeiro número: ");
            double num1 = Double.parseDouble(scanner.nextLine());

            System.out.print("Escolha a operação (+, -, *, /): ");
            String operacao = scanner.nextLine();

            System.out.print("Digite o segundo número: ");
            double num2 = Double.parseDouble(scanner.nextLine());

            double resultado = calculadora.calcular(num1, num2, operacao);
            System.out.println("Resultado: " + resultado);

        } catch (NumberFormatException e) {
            System.out.println("Erro: entrada inválida. Digite apenas números.");
        } catch (ArithmeticException e) {
            System.out.println("Erro de cálculo: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("Fim.");
        }
    }
}

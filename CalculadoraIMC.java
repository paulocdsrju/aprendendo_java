import java.util.Scanner;

public class CalculadoraIMC {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Digite seu peso em kg: ");
            double peso = lerPositivo(scanner);
            System.out.print("Digite sua altura em metros: ");
            double altura = lerPositivo(scanner);
            double imc = peso / altura / altura;
            if (!Double.isFinite(imc) || imc <= 0) {
                throw new IllegalArgumentException("Resultado fora do intervalo numérico.");
            }
            System.out.printf("Seu IMC é: %.2f%n", imc);
            System.out.println("Classificação: " + classificar(imc));
            System.out.println("Exercício educacional; não substitui avaliação de saúde.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static double lerPositivo(Scanner scanner) {
        if (!scanner.hasNextDouble()) {
            throw new IllegalArgumentException("Informe um número válido.");
        }
        double valor = scanner.nextDouble();
        if (!Double.isFinite(valor) || valor <= 0) {
            throw new IllegalArgumentException("Informe um número positivo e finito.");
        }
        return valor;
    }

    static String classificar(double imc) {
        if (imc < 18.5) return "Abaixo do peso";
        if (imc < 25) return "Peso normal";
        if (imc < 30) return "Sobrepeso";
        if (imc < 35) return "Obesidade grau 1";
        if (imc < 40) return "Obesidade grau 2";
        return "Obesidade grau 3";
    }
}

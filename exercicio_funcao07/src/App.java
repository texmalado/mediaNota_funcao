import java.util.Scanner;

public class App {

    public static double calcularMedia(Scanner scanner) {
        double soma = 0;
        int contador = 0;

        while (true) {
            System.out.print("Digite a nota (-1 para sair): ");
            double nota = scanner.nextDouble();

            if (nota == -1) {
                break;
            }

            if (nota >= 0 && nota <= 10) {
                soma += nota;
                contador++;
            } else {
                System.out.println("Nota inválida, ignorada.");
            }
        }

        if (contador == 0) {
            System.out.println("Nenhuma nota válida foi informada.");
            return 0;
        }

        return soma / contador;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double media = calcularMedia(scanner);
        System.out.println("Média: " + media);

        scanner.close();
    }
}
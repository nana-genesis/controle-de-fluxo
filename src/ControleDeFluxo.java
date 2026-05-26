import java.util.Scanner;

/**
 * Classe para calcular a média de 4 notas e validar a situação do aluno.
 * Utiliza controle de fluxo (if/else) para aprovação, recuperação ou reprovação.
 *
 * @author SeuNome
 * @version 1.0
 */
public class ControleDeFluxo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SISTEMA DE NOTAS ===");
        System.out.println("Digite as 4 notas do aluno:");

        // Leitura das 4 notas
        System.out.print("Nota 1: ");
        double nota1 = scanner.nextDouble();

        System.out.print("Nota 2: ");
        double nota2 = scanner.nextDouble();

        System.out.print("Nota 3: ");
        double nota3 = scanner.nextDouble();

        System.out.print("Nota 4: ");
        double nota4 = scanner.nextDouble();

        // Cálculo da média
        double media = (nota1 + nota2 + nota3 + nota4) / 4;

        // Exibição das notas e média
        System.out.println("\n=== RESULTADO ===");
        System.out.println("Notas: " + nota1 + ", " + nota2 + ", " + nota3 + ", " + nota4);
        System.out.println("Média: " + String.format("%.2f", media));

        // Estrutura de controle de fluxo (validação)
        System.out.print("Situação: ");

        if (media >= 7) {
            System.out.println("APROVADO!");
        } else if (media >= 5) {
            System.out.println("RECUPERAÇÃO!");
        } else {
            System.out.println("REPROVADO!");
        }

        scanner.close();
    }
}
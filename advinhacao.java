import java.util.Scanner;
import java.util.Random;

public class advinhacao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(100) + 1; // número entre 1 e 100
        int tentativas = 0;
        int chute = 0;

        System.out.println("=== Jogo de Adivinhação ===");
        System.out.println("Tente adivinhar o número entre 1 e 100!");

        while (chute != numeroSecreto) {
            System.out.print("Seu chute: ");
            chute = scanner.nextInt();
            tentativas++;

            if (chute < numeroSecreto) {
                System.out.println("Muito baixo! Tente de novo.");
            } else if (chute > numeroSecreto) {
                System.out.println("Muito alto! Tente de novo.");
            } else {
                System.out.println("Parabéns! Você acertou em " + tentativas + " tentativas!");
            }
        }

        if (tentativas <= 5) {
            System.out.println("Uau, você é muito bom nisso!");
        } else if (tentativas <= 10) {
            System.out.println("Bom jogo! Continue praticando.");
        } else {
            System.out.println("Foi difícil, mas conseguiu!");
        }

        scanner.close();
    }
}
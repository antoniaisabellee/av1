import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];
        double[] mediasBimestrais = new double[4];
        double[] mediasSemestrais = new double[2];

        // Coleta das 8 notas anuais
        System.out.println("Digite as 8 notas anuais:");
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        // Calculando as médias bimestrais
        // Cada bimestre tem 2 notas
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[2 * i] + notas[2 * i + 1]) / 2;
        }

        // Calculando as médias semestrais
        // Cada semestre tem 2 bimestres
        for (int i = 0; i < 2; i++) {
            mediasSemestrais[i] = (mediasBimestrais[2 * i] + mediasBimestrais[2 * i + 1]) / 2;
        }

        // Calculando a média final
        double mediaFinal = 0;
        for (double mediaBimestre : mediasBimestrais) {
            mediaFinal += mediaBimestre;
        }
        mediaFinal /= 4;

        // Exibindo os resultados
        System.out.println("\nMédias Bimestrais:");
        for (int i = 0; i < mediasBimestrais.length; i++) {
            System.out.printf("Bimestre %d: %.2f
                    ", i + 1, mediasBimestrais[i]);
        }

        System.out.println("\nMédias Semestrais:");
        for (int i = 0; i < mediasSemestrais.length; i++) {
            System.out.printf("Semestre %d: %.2f
                    ", i + 1, mediasSemestrais[i]);
        }

        System.out.printf("\nMédia Final: %.2f
                ", mediaFinal);

                scanner.close();
    }
}

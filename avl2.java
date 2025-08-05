import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicitar a entrada da temperatura em Celsius
        System.out.print("Digite a temperatura em graus Celsius (°C): ");
        double celsius = scanner.nextDouble();

        // Converter Celsius para Fahrenheit
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;

        // Converter Celsius para Kelvin
        double kelvin = celsius + 273.15;

        // Exibir os resultados de forma clara
        System.out.println("\nTemperatura original: " + celsius + "°C");
        System.out.println("Convertida para Fahrenheit: " + fahrenheit + "°F");
        System.out.println("Convertida para Kelvin: " + kelvin + " K");

        scanner.close();
    }
}
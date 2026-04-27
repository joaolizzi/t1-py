import java.util.Scanner;

public class Ex02 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double celsius;
        double fahrenheit;

        System.out.print("Digite a temperatura em Celsius: ");
        celsius = scanner.nextDouble();

        fahrenheit = (celsius * 9 / 5) + 32;

        System.out.println("Temperatura em Fahrenheit: " + fahrenheit);

        scanner.close();
    }
}
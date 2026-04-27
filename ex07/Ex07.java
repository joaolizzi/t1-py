import java.util.Scanner;

public class Ex07 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String resposta;
        int contador = 0;

        System.out.print("Telefonou para a vítima? (s/n): ");
        resposta = scanner.next();
        if (resposta.equalsIgnoreCase("s")) {
            contador++;
        }

        System.out.print("Esteve no local do crime? (s/n): ");
        resposta = scanner.next();
        if (resposta.equalsIgnoreCase("s")) {
            contador++;
        }

        System.out.print("Mora perto da vítima? (s/n): ");
        resposta = scanner.next();
        if (resposta.equalsIgnoreCase("s")) {
            contador++;
        }

        System.out.print("Devia para a vítima? (s/n): ");
        resposta = scanner.next();
        if (resposta.equalsIgnoreCase("s")) {
            contador++;
        }

        System.out.print("Já trabalhou com a vítima? (s/n): ");
        resposta = scanner.next();
        if (resposta.equalsIgnoreCase("s")) {
            contador++;
        }

        if (contador == 2) {
            System.out.println("Suspeita");
        } else if (contador == 3 || contador == 4) {
            System.out.println("Cúmplice");
        } else if (contador == 5) {
            System.out.println("Assassino");
        } else {
            System.out.println("Inocente");
        }

        scanner.close();
    }
}
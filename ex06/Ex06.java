import java.util.Scanner;

public class Ex06 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int ano;
        boolean bissexto;

        System.out.print("Digite o ano: ");
        ano = scanner.nextInt();

        bissexto = (ano % 400 == 0) || (ano % 4 == 0 && ano % 100 != 0);

        if (bissexto) {
            System.out.println("É bissexto");
        } else {
            System.out.println("Não é bissexto");
        }

        scanner.close();
    }
}
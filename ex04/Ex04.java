import java.util.Scanner;

public class Ex04 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int valor;
        int nota100, nota50, nota10, nota5, nota1;

        System.out.print("Digite o valor do saque: ");
        valor = scanner.nextInt();

        nota100 = valor / 100;
        valor = valor % 100;

        nota50 = valor / 50;
        valor = valor % 50;

        nota10 = valor / 10;
        valor = valor % 10;

        nota5 = valor / 5;
        valor = valor % 5;

        nota1 = valor;

        if (nota100 > 0)
            System.out.println(nota100 + " nota(s) de R$100");

        if (nota50 > 0)
            System.out.println(nota50 + " nota(s) de R$50");

        if (nota10 > 0)
            System.out.println(nota10 + " nota(s) de R$10");

        if (nota5 > 0)
            System.out.println(nota5 + " nota(s) de R$5");

        if (nota1 > 0)
            System.out.println(nota1 + " nota(s) de R$1");

        scanner.close();
    }
}
import java.util.Scanner;

public class Ex05 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n1, n2, n3;
        int menor, meio, maior;

        System.out.print("Digite o primeiro número: ");
        n1 = scanner.nextInt();

        System.out.print("Digite o segundo número: ");
        n2 = scanner.nextInt();

        System.out.print("Digite o terceiro número: ");
        n3 = scanner.nextInt();

        if (n1 <= n2 && n1 <= n3) {
            menor = n1;
        } else if (n2 <= n1 && n2 <= n3) {
            menor = n2;
        } else {
            menor = n3;
        }

        if (n1 >= n2 && n1 >= n3) {
            maior = n1;
        } else if (n2 >= n1 && n2 >= n3) {
            maior = n2;
        } else {
            maior = n3;
        }

        meio = (n1 + n2 + n3) - menor - maior;

        System.out.println("Números em ordem crescente:");
        System.out.println(menor);
        System.out.println(meio);
        System.out.println(maior);

        scanner.close();
    }
}
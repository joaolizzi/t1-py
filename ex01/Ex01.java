import java.util.Scanner;

public class Ex01 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double a, b, c, d;
        double x1, x2;
        double y1, y2;

        System.out.print("Digite o valor de a: ");
        a = scanner.nextDouble();

        System.out.print("Digite o valor de b: ");
        b = scanner.nextDouble();

        System.out.print("Digite o valor de c: ");
        c = scanner.nextDouble();

        System.out.print("Digite o valor de d: ");
        d = scanner.nextDouble();

        System.out.print("Digite o valor de x1: ");
        x1 = scanner.nextDouble();

        System.out.print("Digite o valor de x2: ");
        x2 = scanner.nextDouble();

        y1 = (a * x1) + (b * x2);
        y2 = (c * x1) + (d * x2);

        System.out.println("y1 = " + y1);
        System.out.println("y2 = " + y2);

        scanner.close();
    }
}
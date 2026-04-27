import java.util.Scanner;

public class Ex08 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int lados;
        double lado;
        double area;

        System.out.print("Digite o número de lados: ");
        lados = scanner.nextInt();

        System.out.print("Digite a medida do lado (cm): ");
        lado = scanner.nextDouble();

        if (lados < 3) {

            System.out.println("NÃO É UM POLÍGONO");

        } else if (lados > 5) {

            System.out.println("POLÍGONO NÃO IDENTIFICADO");

        } else if (lados == 3) {

            area = (Math.sqrt(3) / 4) * Math.pow(lado, 2);

            System.out.println("TRIÂNGULO");
            System.out.println("Área: " + area);

        } else if (lados == 4) {

            area = Math.pow(lado, 2);

            System.out.println("QUADRADO");
            System.out.println("Área: " + area);
    
        } else {

            System.out.println("PENTÁGONO");

        }

        scanner.close();
    }
}
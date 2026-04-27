import java.util.Scanner;

public class Ex03 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double distancia;
        double combustivel;
        double consumoMedio;

        System.out.print("Digite a distância percorrida (km): ");
        distancia = scanner.nextDouble();

        System.out.print("Digite o combustível gasto (litros): ");
        combustivel = scanner.nextDouble();

        consumoMedio = distancia / combustivel;

        System.out.println("Consumo médio: " + consumoMedio + " km/l");

        scanner.close();
    }
}   
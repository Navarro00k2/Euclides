import java.util.Scanner;

public class Euclides {

    // Algoritmo de Euclides para calcular el Máximo Común Divisor (MCD)
    public static int mcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduce el primer numero: ");
        int num1 = scanner.nextInt();

        System.out.print("Introduce el segundo numero: ");
        int num2 = scanner.nextInt();

        int resultado = mcd(num1, num2);
        System.out.println("El MCD de " + num1 + " y " + num2 + " es: " + resultado);

        scanner.close();
    }
}
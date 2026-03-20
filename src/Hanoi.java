import java.util.Scanner;

public class Hanoi {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite la cantidad de discos: ");
        int n = scanner.nextInt();
        System.out.println("Movimientos necesarios: "+ contarMovimientos(n));
    }

    public static int contarMovimientos(int n){ //formula 2^n - 1
        return (int) (Math.pow(2,n) - 1);
    }
}

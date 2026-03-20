import java.util.Scanner;

public class contarUnos {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Tam del arreglo: ");
        int n = scanner.nextInt();

        int[] a = new int[n];

        System.out.println("Ingresa los elementos:");
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
        }

        System.out.println(counterDeUnos(a));
    }

    public static int counterDeUnos(int[] a) {
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == 1) count++;
        }
        return count;
    }
}

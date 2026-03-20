import java.util.Scanner;

public class InvertirString {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese un string: ");
        String string = scanner.nextLine();
    }

    public static String invertirString(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = s.length() - 1; i >= 0; i--) {
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }
}

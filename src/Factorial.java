import java.util.Scanner;

public class Factorial {
    static void main(String[] args) {
        int n = 5;
        int result = factorialIterativo(n);
        System.out.println(result);
    }

    public static int factorialIterativo(int n){
        int result = 1;
        while(n>1){
            result *= n;
            n--;
        }
        return result;
    }

    //RECURSIVIDAD EN COLA, quiere decir que la funcion recursiva es lo ultimo que se llama
    public static int factorial(int n, int accumulator){
        if(n <= 1)
            return accumulator;
        return factorial(n-1, accumulator * n);
    }
}

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el primer numero");
        double a = sc.nextDouble();
        System.out.println("Ingrese el segundo numero");
        double b = sc.nextDouble();

        Operaciones calculadora = new Operaciones();
        double resultado1 = calculadora.suma(a, b);
        double resultado2 = calculadora.resta(a, b);
        double resultado3 = calculadora.mult(a, b);
        double resultado4 = calculadora.div(a, b);

        System.out.println("Suma:" +resultado1);
        System.out.println("Resta:" +resultado2);
        System.out.println("Multiplicacion:" +resultado3);
        System.out.println("Division:" +resultado4);
    }
}

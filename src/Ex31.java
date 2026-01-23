import java.util.Scanner;

public class Ex31 {

    static double calculadora(int num1, int num2) {
        double resultado = num1 / num2;
        return (double) resultado;

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite o primeiro valor");
        int num1 = scanner.nextInt();

        System.out.println("digite o primeiro valor");
        int num2 = scanner.nextInt();

        try {
            System.out.println(calculadora(num1, num2));

        } catch (java.lang.ArithmeticException e) {
            System.out.println("não podes dividir por zero ou deixar vazio animal");

        } catch (NullPointerException e) {
            System.out.println("não podes dividir por zero ou deixar vazio animal");
        }
    }
}

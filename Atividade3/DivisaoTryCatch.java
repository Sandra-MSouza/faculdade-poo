import java.util.Scanner;

public class DivisaoTryCatch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Digite um número: ");
            int num = sc.nextInt();
            int resultado = num / 0;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Erro: não é possível dividir por zero.");
        }

        sc.close();
    }
}

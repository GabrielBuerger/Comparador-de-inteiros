import java.util.Scanner;

public class ComparadorNumeros{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o primeiro número inteiro: ");
        int numero1 = input.nextInt();

        System.out.print("Digite o segundo número inteiro: ");
        int numero2 = input.nextInt();

        if (numero1 > numero2) {
            System.out.println("O maior número é: " + numero1 + ".");
        } else if (numero2 > numero1) {
            System.out.println("O maior número é: " + numero2 + ".");
        } else {
            System.out.println("Os números são iguais!");
        }

        input.close();
    }
}
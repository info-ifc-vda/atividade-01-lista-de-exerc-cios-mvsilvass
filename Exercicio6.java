import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner leitoDoTeclado = new Scanner(System.in);

        int numero, fatorial, contador;

        System.out.println("Insira um numero: ");
        numero = leitoDoTeclado.nextInt();

        fatorial = 1;
        contador = numero; 

        while (contador != 0) {
            fatorial *= contador;
            contador--;
        }

        System.out.println("\nO fatorial de " + numero + " é " + fatorial);

        leitoDoTeclado.close();
    }
}

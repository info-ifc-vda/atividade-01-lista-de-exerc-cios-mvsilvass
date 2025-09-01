import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner leitorDoLeitor = new Scanner(System.in);
        int numero1, numero2;
        int fatorial = 1;
        int contador = 1;

        System.out.println("Insira um numero: ");
        numero1 = leitorDoLeitor.nextInt();

        System.out.println("Insira um numero: ");
        numero2 = leitorDoLeitor.nextInt();
        
        System.out.println();
        while (contador < numero2) {
            fatorial *= contador;

            if(contador > numero1){
                System.out.println("O fatorial de " + contador + " é " + fatorial);
            }
            
            contador++;
        }
        
        leitorDoLeitor.close();
    }
}

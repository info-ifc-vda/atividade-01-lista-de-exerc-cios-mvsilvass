import java.util.Scanner;

public class Exercicio9 {
    public static void main(String[] args) {
        Scanner leitorDoTeclado = new Scanner(System.in);

        int numero;
        int divisor = 2;
        boolean numeroPrimo = true;

        System.out.println("Insira um numero: ");
        numero = leitorDoTeclado.nextInt();

        if(numero > 0){
            while(divisor != numero){
                if(numero % divisor == 0 || numero == 1){
                    numeroPrimo = false;
                    break;  
                }

                divisor++;
            }

            if(numeroPrimo){
                System.out.println(numero + " é numero primo");
            }else{
                System.out.println(numero + " não é numero primo");
            }
        }else{
            System.out.println("Numero invalido! ");
        }
        

        leitorDoTeclado.close();
    }
}

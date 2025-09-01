import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner leitorDoTeclado = new Scanner(System.in);
        int contadorPrimos = 0;
        int contador = 0;
        int divisor = 2;
        int numero;
        boolean numeroPrimo = true;

        while(contador < 10) {
            System.out.println("Insira um número: ");
            numero = leitorDoTeclado.nextInt();

            if(numero > 0){
                while(numero != divisor) {
                    if(numero % divisor == 0 || numero == 1){
                        numeroPrimo = false;
                        break;
                    }   
                    
                    divisor++;
                }

                if(numeroPrimo){
                    contadorPrimos++;
                }

                numeroPrimo = true;
                contador++;
                divisor = 2;
            }else{
                System.out.println("Número inválido! ");
            }
        }

        System.out.println("Entre os 10 numeros digitados,  " + contadorPrimos + " sao primos");
        leitorDoTeclado.close();
    }
}

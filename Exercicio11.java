import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner leitoDoTeclado = new Scanner(System.in);
        int contNumeros = 0;
        int[] numeros = new int[1000000];
        int numero;

        while(true){
            System.out.println("\nInsira um numero: (número negativo ou 0 para sair)");
            numero = leitoDoTeclado.nextInt();
            
            if(numero <= 0) break;

            numeros[contNumeros] = numero;
            contNumeros++;

            for (int i = 0; i < 50; i++) {
                System.out.println();
            }

            for(int i = 0; i < contNumeros; i++){
                if(i == 0 || i % 20 == 0){
                    System.out.println("Valor\t\tCubo\t\tRaiz quadrada\t");
                }
            
                System.out.println(numeros[i] + "\t\t" + Math.pow(numeros[i], 3) + "\t\t" + Math.sqrt(numeros[i]));
            }

        }

        leitoDoTeclado.close();
    }
}

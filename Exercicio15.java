import java.util.Random;

public class Exercicio15 {
    public static void main(String[] args) {
        int[][] matriz = new int[7][7];
        int[] maioresNumerosDasLinhas = new int[7];
        int[] menoresNumerosDasColunas = new int[7];

        int maiorNumero = 0;
        int menorNumero = 0;

        Random random = new Random();

        System.out.println("\nMatriz");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                matriz[i][j]= random.nextInt(50) + 1;

                System.out.print(matriz[i][j] + "\t");   
            }

            System.out.println();
        }

        for (int i = 0; i < matriz.length; i++) {
            for(int j = 0; j < matriz.length; j++) {
                if(j == 0 || matriz[i][j] > maiorNumero){
                    maiorNumero = matriz[i][j];
                }

                if(j == 0 || matriz[j][i] < menorNumero){
                    menorNumero = matriz[j][i];
                }
            }

            maioresNumerosDasLinhas[i] = maiorNumero;
            menoresNumerosDasColunas[i] = menorNumero;
        }

        System.out.println("\nMaiores numeros das linhas");
        for (int numero : maioresNumerosDasLinhas) {
            System.out.print(numero + "\t");
        }

        System.out.println("\n\nMenores numeros das linhas");
        for (int numero : menoresNumerosDasColunas) {
            System.out.print(numero + "\t");
        }

    }
}

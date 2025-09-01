import java.util.Random;

public class Exercicio13 {
    public static void main(String[] args) {
        int[] vetor1 = new int[10];
        int[] vetor2 = new int[5];
        
        int[] resultante1 = new int[10];
        int[] resultante2 = new int[10];

        int indexResultante1 = 0;
        int indexResultante2 = 0;
        int quantDivisores = 0;
        int somaVetor2 = 0;

        Random rand = new Random();

        for(int i = 0; i < 10; i++){
            vetor1[i] = rand.nextInt(50) + 1;

            if(i < 5){
                vetor2[i] = rand.nextInt(10) + 1;
            }
        }

        System.out.println("\nVetor 1");
        for(int i = 0; i < vetor1.length; i++){
            System.out.print(vetor1[i] + "\t");
        }

        System.out.println("\nVetor 2");
        for(int i = 0; i < vetor2.length; i++){
            System.out.print(vetor2[i] + "\t");
            somaVetor2 += vetor2[i];
        }

        for(int i = 0; i < 10; i++){
            if(vetor1[i] % 2 == 0){
                resultante1[indexResultante1] = vetor1[i] + somaVetor2;
                indexResultante1++;
            }else{
                quantDivisores = 0;

                for(int j = 0; j < 5; j++){
                    if(vetor1[i] % vetor2[j] == 0){
                        quantDivisores++;
                    }
                }
                
                resultante2[indexResultante2] = quantDivisores;
                indexResultante2++;
            }
        }

        System.out.println("\nResultante 1");
        for(int i = 0; i < resultante1.length; i++){
            System.out.print(resultante1[i] + "\t");
        }
        
        System.out.println("\nResultante 2");
        for(int i = 0; i < resultante2.length; i++){
            System.out.print(resultante2[i] + "\t");
        }

    }
}
public class Exercicio12 {
    public static void main(String[] args) {
        int[] vetor1 = new int[10];
        int[] vetor2 = new int[10];
        int[] vetor3 = new int[10];

        for(int i = 0; i < 10; i++) {
            vetor1[i] = (int) (Math.random() * 10);  
            vetor2[i] = (int) (Math.random() * 10);
        }

        System.out.println("\nPrimeiro vetor");
        for(int i = 0; i < vetor1.length; i++) {
            System.out.printf(vetor1[i] + "\t");
        }

        System.out.println("\nSegundo vetor");
        for(int i = 0; i < vetor2.length; i++) {
            System.out.printf(vetor2[i] + "\t");
        }

        System.out.println("\nTerceiro vetor");
        for(int i = 0; i < 10; i++) {
            for(int j = 0; j < 10; j++){
                if(vetor1[i] == vetor2[j]){
                    vetor3[i] = vetor1[i];
                }
            }

            if(vetor3[i] != 0){
                System.out.printf(vetor3[i] + "\t");
            }
        }    
    }
}

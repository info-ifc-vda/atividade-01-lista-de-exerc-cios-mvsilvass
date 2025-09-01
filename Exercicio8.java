import java.util.Scanner;

public class Exercicio8 {
    public static void main(String[] args) {
        Scanner leitorDoTeclado = new Scanner(System.in);

        System.out.println("Insira o valor total da compra: ");
        double valorTotal = leitorDoTeclado.nextDouble();

        System.out.println("\nInsira o valor pago: ");
        double valorPago = leitorDoTeclado.nextDouble();


        leitorDoTeclado.close();
        
        if(valorPago < valorTotal){
            System.out.println("\nO valor pago não é suficiente...");
        }else if(valorPago == valorTotal){
            System.out.println("\nSem troco...");
        }else{
            double valorTroco = Math.abs(valorTotal - valorPago);
            int centavos = (int)Math.round(valorTroco * 100);

            System.out.printf("Troco: R$ %.2f\n", valorTroco);

            int[] valores = {10000, 5000, 2000, 1000, 500, 200, 100, 50, 25, 10, 5 }; 
            String[] nomes = {"R$100", "R$50", "R$20", "R$10", "R$5", "R$2", "R$1", "R$0.50", "R$0.25", "R$0.10", "R$0.05"};
            int quantidade;

            for(int i = 0; i < valores.length; i++){
                quantidade = centavos / valores[i];

                if(quantidade > 0){
                    if(i <= 6){
                        System.out.println(quantidade + " nota(s) de " + nomes[i]);
                    }else{
                        System.out.println(quantidade + " moeda(s) de " + nomes[i]);
                    }
                    
                    centavos %= valores[i];
                }
            }

        }
    }
}

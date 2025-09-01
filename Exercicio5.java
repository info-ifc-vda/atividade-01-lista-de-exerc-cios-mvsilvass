import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner leitorDoTeclado = new Scanner(System.in);

        int totalDeTimes = 5;
        int jogadoresPorTime = 11;

        double[] mediasIdades = new double[totalDeTimes];
        double mediaAlturaDoCampeonato = 0;
        double porcentagemMais80Kg = 0;
        int menoresDeIdade = 0;
        double somaIdades = 0;

        double altura;
        double peso;
        int idade;

        for(int i = 0; i < totalDeTimes; i++){
            for(int j = 0; j < jogadoresPorTime; j++){
                System.out.println("\nInsira a idade do jogador: ");
                idade = leitorDoTeclado.nextInt();

                System.out.println("\nInsira a altura do jogador: ");
                altura = leitorDoTeclado.nextDouble();

                System.out.println("\nInsira a peso do jogador: ");
                peso = leitorDoTeclado.nextDouble();

                mediaAlturaDoCampeonato += altura;

                if (idade < 18) {
                    menoresDeIdade++;
                }

                if(peso > 80){
                    porcentagemMais80Kg++;
                }

                somaIdades += idade;
            }

            mediasIdades[i] = somaIdades / jogadoresPorTime;
            somaIdades = 0;
        }
        
        System.out.println("\n-----------------------------------------------------");
        for(int i = 0; i < mediasIdades.length; i++){
            System.out.println("Media da idade do " + (i + 1) + "º time: " + mediasIdades[i]);
        }

        System.out.println("Quantidade de jogadores menores de idade: " + menoresDeIdade);
        System.out.println("Media da altura dos jogadores do campeonado: " + (mediaAlturaDoCampeonato / (totalDeTimes * jogadoresPorTime)));
        System.out.println("Porcentagem de jogadores que pesam mais que 80kg: " + (porcentagemMais80Kg / (totalDeTimes * jogadoresPorTime)) + "%");

        leitorDoTeclado.close();
    }
}

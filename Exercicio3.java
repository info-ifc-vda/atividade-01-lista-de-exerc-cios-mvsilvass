import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) { 
        String classificacao = new String();
        int[] angulos = new int[3];
        int[] lados = new int[3];

        Scanner leitorDoTeclado = new Scanner(System.in);

        for(int i = 0; i < lados.length; i++){
            System.out.println("Insira o " + (i + 1) + "º lado do triangulo: ");
            lados[i] = leitorDoTeclado.nextInt();
        }

        for(int i = 0; i < angulos.length; i++){
            System.out.println("Insira o " + (i + 1) + "º angulo do triangulo: ");
            angulos[i] = leitorDoTeclado.nextInt();
        }


        if(lados[0] < lados[1] + lados[2] && lados[1] < lados[0] + lados[2] && lados[2] < lados[0] + lados[1]){
            if(angulos[0] + angulos[1] + angulos[2] == 180){
                if(lados[0] == lados[1] && lados[1] == lados[2]){
                    classificacao = "equilátero";

                }else if(lados[0] == lados[1] || lados[0] == lados[2] || lados[1] == lados[2]){
                    classificacao = "isósceles";

                }else{
                    classificacao = "escaleno";
                }

                if(angulos[0] > 90 || angulos[1] > 90 || angulos[2] > 90){
                    classificacao = classificacao + " obtusângulo";

                }else if(angulos[0] == 90 || angulos[1] == 90 || angulos[2] == 90){
                    classificacao = classificacao + " retângulo";

                }else{
                    classificacao = classificacao + " acutângulo";
                }

                System.out.println("Triangulo " + classificacao);

            }else{
                System.out.println("A soma dos angulos nao corresponde a um tringulo! ");
            }
        }else{
            System.out.println("Esse tringulo nao existe! ");
        }

        leitorDoTeclado.close();
    }
}

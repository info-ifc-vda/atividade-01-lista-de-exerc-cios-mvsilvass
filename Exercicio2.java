import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args){
        Scanner leitorDoTeclado = new Scanner(System.in);

        double salarioMinimo;
        int quilowattsConsumidos;
        double valorQuilowatts;
        double consumo;

        System.out.println("Insira o valor do salario minimo: ");
        salarioMinimo = leitorDoTeclado.nextDouble();

        System.out.println("Insira a quantidade de quilowatts consumidos: ");
        quilowattsConsumidos = leitorDoTeclado.nextInt();

        valorQuilowatts = salarioMinimo * 0.01;
        consumo = valorQuilowatts * quilowattsConsumidos;

        System.out.println("Valor do quilowatts: " + valorQuilowatts);
        System.out.println("Valor a pagar: " + consumo);

        leitorDoTeclado.close();
    }
}

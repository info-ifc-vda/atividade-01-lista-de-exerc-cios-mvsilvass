import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args){
        Scanner leitorDoTeclado = new Scanner(System.in);

        int horasTrabalhadas;
        double imposto = 0.3;
        double valorHora;
        double salario;

        System.out.println("Insira a quantidade de horas trabalhas: ");
        horasTrabalhadas = leitorDoTeclado.nextInt();

        System.out.println("Insira o valor da hora trabalhada: ");
        valorHora = leitorDoTeclado.nextDouble();

        salario = horasTrabalhadas * valorHora;
        salario = salario - (salario * imposto);

        System.out.println("Salario: " + salario);

        leitorDoTeclado.close();
    }
}

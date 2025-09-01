import java.util.Scanner;

public class Exercicio4{
    public static void main(String[] args){
        int codigo;
        int quantidade;
        double preco = 0;
        double desconto;
        double total;

        Scanner leitorDoTeclado = new Scanner(System.in);

        System.out.println("Insira o codigo do produto: ");
        codigo = leitorDoTeclado.nextInt();

        System.out.println("Insira a quantidade de produtos: ");
        quantidade = leitorDoTeclado.nextInt();

        if(codigo >= 1 && codigo <= 10){
            preco = 10.0;
        }else if(codigo > 10 && codigo <= 20){
            preco = 15.0;
        }else if(codigo > 20 && codigo <= 30){
            preco = 20.0;
        }else if(codigo > 30 && codigo <= 40){
            preco = 40.0;
        }else{
            System.out.println("\nCodigo invalido!");
        }

        total = preco * quantidade;

        if(total < 250){
            desconto = 0.05;
        }else if(total <= 500){
            desconto = 0.10;
        }else{
            desconto = 0.15;
        }

        System.out.println("\n----------------------------------------");
        System.out.println("Preço unitário: " + preco);
        System.out.println("Valor do desconto: " +  total * desconto);
        System.out.println("Preço total sem desconto: " + total);
        System.out.println("Preço total com desconto:" + (total - (total * desconto)));
        
        leitorDoTeclado.close();
    }
}
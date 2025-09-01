import java.util.Scanner;

public class Exercicio14{
   public static void main(String[] args){
        Scanner leitorDoTeclado = new Scanner(System.in);

        int NUM_CONTAS = 1;
        int[] codigos = new int[NUM_CONTAS];
        double[] saldos = new double[NUM_CONTAS];
        boolean codigoValido;
        int codigo, opcao;
        double saldo;

        for(int i = 0; i < NUM_CONTAS; i++){
            do{   
                System.out.println("\nInsira o codigo da conta: ");
                codigo = leitorDoTeclado.nextInt();

                codigoValido = true;
                for(int j = 0; j < i; j++){
                    if(codigos[j] == codigo){
                        System.out.println("\nCódigo já cadastrado! ");
                        codigoValido = false;
                        break;
                    }
                }


            }while(!codigoValido);

            codigos[i] = codigo;

            System.out.println("\nInsira o saldo da conta: ");
            saldos[i] = leitorDoTeclado.nextDouble();

        }

        while(true){
            System.out.println("\n ========= MENU =========");
            System.out.println("1 - Efetuar depósito");
            System.out.println("2 - Efetuar saque");
            System.out.println("3 - Consultar o ativo bancário");
            System.out.println("4 - Finalizar programa");
            opcao = leitorDoTeclado.nextInt();

            if(opcao == 4){
                System.out.println("\nSaindo....");
                break;
            }

            switch(opcao) {
                case 1:
                    System.out.println("\nInsira o valor para deposito: ");
                    saldo = leitorDoTeclado.nextDouble();

                    System.out.println("\nInsira o codigo da conta: ");
                    codigo = leitorDoTeclado.nextInt();

                    for (int i = 0; i < codigos.length; i++){
                        if(codigos[i] == codigo){
                            saldos[i] += saldo;
                        }
                    }
                      
                    break;

                case 2:
                    System.out.println("\nInsira o valor do saque: ");
                    saldo = leitorDoTeclado.nextDouble();

                    System.out.println("\nInsira o codigo da conta: ");
                    codigo = leitorDoTeclado.nextInt();

                    for (int i = 0; i < codigos.length; i++){
                        if(codigos[i] == codigo){
                            if(saldo <= saldos[i]){
                                saldos[i] -= saldo;
                            }else{
                                System.out.println("\nValor insuficiente...");
                            }
                        }
                    }

                    break;

                case 3:
                    double totalSaldos = 0;

                    for (int i = 0; i < NUM_CONTAS; i++) {
                        totalSaldos += saldos[i];
                    }

                    System.out.println("\nAtivo bancário total: R$ " + totalSaldos);
                    break;

                default:
                    System.out.println("\nOperação inválido...");
                    break;
            }
        }

        leitorDoTeclado.close();
    } 
}
    
package classes.contabancaria;
import java.util.Scanner;

public class Menu {
    private ContaBancaria conta;
    Scanner sc = new Scanner(System.in);
    public Menu(ContaBancaria conta){
        this.conta = conta;
    }
    
    public void IniciarMenu(){
        System.out.println("Insira o nome do titular da conta:");
        String nome = sc.nextLine();
        ContaBancaria conta = new ContaBancaria(nome, 0);
        while(true){
            System.out.println(conta.titular + ", seu saldo atual é de: " + conta.saldo);
            System.out.println("Insira a operação que deseja realizar(Deposito; Saque)");
            String input = sc.nextLine();
            if(input.equalsIgnoreCase("deposito")){
                System.out.println("Insira o valor a ser depositado: ");
                int deposito = sc.nextInt();
                conta.depositar(deposito);
            }else if (input.equalsIgnoreCase("saque")) {
                System.out.println("Insira o quanto será sacado da conta: ");
                int saque = sc.nextInt();
                conta.sacar(saque);
            }
        }
    }

}

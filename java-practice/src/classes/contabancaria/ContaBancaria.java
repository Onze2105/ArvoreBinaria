package classes.contabancaria;

public class ContaBancaria {

    String titular; 
    double saldo;

    public ContaBancaria(String titular, double saldo){
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double valor){
        saldo = saldo + valor;
    }

    public void sacar(double valor){
        if(valor < 0){
            System.out.println("Impossível sacar valor negativo.");
        } else if (saldo < valor){
            System.out.println("Saldo Insuficiente.");
        } else{
            saldo = saldo - valor;
        }
    }
    
    public double mostrarSaldo(double valor){
        return saldo;
    }

}


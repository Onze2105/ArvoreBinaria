package classes.contabancaria;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria(null, 0);
        Menu menu = new Menu(conta);
        menu.IniciarMenu();
    }
}

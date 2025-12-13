import java.util.Scanner;

public class Menu {
    private Arvore arvore;
    Scanner sc = new Scanner(System.in);
    public Menu(Arvore arvore){
        this.arvore = arvore;
    }
    public void iniciarMenu(){
        while (true){
            arvore.emOrdem();
            System.out.println("\nInsira a operação que deseja realizar (Adicionar, Buscar, Remover ou minMax)");
            String input = sc.nextLine();
            if(input.equalsIgnoreCase("adicionar")){
                opAdicionar();
            }else if (input.equalsIgnoreCase("buscar")){
                opBuscar();
            }else if (input.equalsIgnoreCase("remover")){
                opRemover();
            }else if (input.equalsIgnoreCase("minMax")){
                opMinMax();
            }
        }
    }




    public void opAdicionar(){
        while (true) {
        
        System.out.println("\nInsira um nome a ser adicionado na árvore (ou 'sair' para encerrar): ");
        String input = sc.nextLine();
        if (input.equalsIgnoreCase("sair")){
            break;
        }
        arvore.Inserir(input);
        arvore.emOrdem();
    }
    }

    public void opBuscar(){
        while (true){
        System.out.println("Pesquisar nome na árvore, ou 'min' para o menor e 'max' para o maior valor" +
        ": (ou 'sair' para encerrar.)");
        String input = sc.nextLine().trim();

        if (input.equalsIgnoreCase("sair")){
            break;
        }else if (input.equalsIgnoreCase("min")){
                arvore.acharMin();
            } else if (input.equalsIgnoreCase("max")){
                arvore.acharMax();
            } else {
                boolean encontrado = arvore.Buscar(input);
                if(encontrado) {
                    System.out.println("Elemento '" + input + "' encontrado na árvore.");
                }else{
                    System.out.println("Elemento '" + input + "' não encontrado na árvore.");
                }
            }
        }
        
    }
    
    public void opRemover(){
        while (true){
            System.out.println("\nInsira um nome a ser removido da árvore (ou 'sair' para encerrar): ");
            String input = sc.nextLine();
            if (input.equalsIgnoreCase("sair")){
            break;
        }
        arvore.delElem(input);
        arvore.emOrdem();
        }
    }

    public void opMinMax(){
        System.out.println("Valor mínimo da árvore: " + arvore.acharMin());
        System.out.println("Valor máximo da árvore: " + arvore.acharMax());
    }
    
}

public class Main{
    public static void main(String[] args){
        Arvore arvore = new Arvore();

        arvore.Inserir("Filipe");
        arvore.Inserir("Ana");
        arvore.Inserir("Carlos");
        arvore.Inserir("Beatriz");
        arvore.Inserir("Daniel");

        

        System.out.println("Busca por 'Carlos': ");
        if(arvore.Buscar("Carlos") == true){
            System.out.println("Elemento 'Carlos' encontrado na árvore.");
        } else{
            System.out.println("Elemento 'Carlos' não encontrado na árvore.");
        }
        System.out.println("Busca por 'Mariana': ");
        if(arvore.Buscar("Mariana") == true){
            System.out.println("Elemento 'Mariana' encontrado na árvore.");
        } else{
            System.out.println("Elemento 'Mariana' não encontrado na árvore.");
        }
        System.out.print("Elementos em ordem: ");
        arvore.EmOrdem();

        System.out.println("\nValor mínimo da árvore: " + arvore.acharMin());
        System.out.println("\nValor máximo da árvore: " + arvore.acharMax());

    }
}
public class Arvore {

    
    Elemento raiz;

    public Arvore() {
        this.raiz = null;
    }

    public void Inserir(String valor){
        raiz = InserirRecursivo(raiz, valor);
    }

    private Elemento InserirRecursivo(Elemento raiz, String valor){
        if(raiz == null){
            raiz = new Elemento(valor);
            return raiz;
        }

        if(valor.compareTo(raiz.getValor()) < 0){
            raiz.setEsquerda(InserirRecursivo(raiz.getEsquerda(), valor));
        } else if(valor.compareTo(raiz.getValor()) > 0){
            raiz.setDireita(InserirRecursivo(raiz.getDireita(), valor));
            
        }
        return raiz;
    }

    public boolean Buscar(String valor){
        return BuscarRecursivo(raiz, valor);
    }
    
    private boolean BuscarRecursivo(Elemento raiz, String valor){
        if(raiz == null){
            return false;
        }

        if (valor.equals(raiz.getValor())){
            return true;
        }

        if (valor.compareTo(raiz.getValor()) < 0){
            return BuscarRecursivo(raiz.getEsquerda(), valor);
        } else{
            return BuscarRecursivo(raiz.getDireita(), valor);
        }
            
    }

    public void EmOrdem(){
        EmOrdemRecursivo(raiz);
    }

    private void EmOrdemRecursivo(Elemento raiz){
        if(raiz != null){
            EmOrdemRecursivo(raiz.getEsquerda());
            System.out.print(raiz.getValor() + " ");
            EmOrdemRecursivo(raiz.getDireita());
        }
    }

    public String acharMin(){
        return acharMinRecursivo(raiz);
    }

    private String acharMinRecursivo(Elemento raiz){
        if (raiz == null){
            throw new IllegalStateException("A árvore está vazia");
        }

        if (raiz.getEsquerda() == null){
            return raiz.getValor();
        }
        return acharMinRecursivo(raiz.getEsquerda());
    }

    public String acharMax(){
        return acharMaxRecursivo(raiz);
    }

    private String acharMaxRecursivo(Elemento raiz){
        if(raiz == null){
            throw new IllegalStateException("A árvore está vazia");
        }

        if(raiz.getDireita() == null){
            return raiz.getValor();
        }
        return acharMaxRecursivo(raiz.getDireita());
    }
}

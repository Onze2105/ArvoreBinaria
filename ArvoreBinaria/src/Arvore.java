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

    public void emOrdem(){
        emOrdemRecursivo(raiz);
    }

    private void emOrdemRecursivo(Elemento raiz){
        if(raiz != null){
            emOrdemRecursivo(raiz.getEsquerda());
            System.out.print(raiz.getValor() + " ");
            emOrdemRecursivo(raiz.getDireita());
        }
    }

    public String acharMin(){
        return acharMinRecursivo(raiz);
    }

    private String acharMinRecursivo(Elemento raiz){
        if (raiz == null){
            throw new IllegalStateException("A árvore está vazia.");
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
            throw new IllegalStateException("A árvore está vazia.");
        }

        if(raiz.getDireita() == null){
            return raiz.getValor();
        }
        return acharMaxRecursivo(raiz.getDireita());
    }

    static Elemento getSucessor(Elemento curr){
        curr = curr.getDireita();
        while (curr != null && curr.getEsquerda() != null){
            curr = curr.getEsquerda();
        }
        return curr;
    }

    public void delElem(String valor){
        raiz = delElemRec(raiz, valor);
    }

    static Elemento delElemRec(Elemento raiz, String valor){
        if (raiz == null){
            return raiz;
        }

        if(raiz.getValor().compareTo(valor) > 0){
            raiz.setEsquerda(delElemRec(raiz.getEsquerda(), valor));
        } else if(raiz.getValor().compareTo(valor) < 0){
            raiz.setDireita(delElemRec(raiz.getDireita(), valor));
        } else{
            if (raiz.getEsquerda() == null) return raiz.getDireita();
            if (raiz.getDireita() == null) return raiz.getEsquerda();

            Elemento succ = getSucessor(raiz);
            raiz.setValor(succ.getValor());
            raiz.setDireita(delElemRec(raiz.getDireita(), succ.getValor()));
        }
        return raiz;
        

        



    }


}

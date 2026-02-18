public class Elemento {
    private String valor;
    private Elemento esquerda;
    private Elemento direita;

    public Elemento(String valor) {
        this.valor = valor;
        this.esquerda = null;
        this.direita = null;
    }
    

    public String getValor(){
        return valor;
    }

    public String setValor(String valor){
        return this.valor = valor;
    }

    public Elemento getEsquerda(){
        return esquerda;
    }

    public Elemento getDireita(){
        return direita;
    }

    public void setEsquerda(Elemento esquerda){
        this.esquerda = esquerda;
    }

    public void setDireita(Elemento direita){
        this.direita = direita;
    }

    
}

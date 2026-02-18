# Árvore Binária
A árvore binária é uma estrutura hierárquica de dados composta por 'Nós'(descrito como elemento nesse projeto). Cada nó possui o seu valor, e uma referência para um nó que fica ligado ao outro, sempre à esquerda ou direita, dependendo se for menor ou maior, respectivamente.
Ela oferece uma forma de buscar os dados eficientemente e inserções e remoções que mantém a estrutura balanceada.


## Organização da árvore binária <br>
<img width="1536" height="1024" alt="image" src="https://github.com/user-attachments/assets/b82f8830-c4d2-4fc7-b6e4-111b2e109bb9" />

<br>
<ul>
  <li>O nó raíz da árvore binária é 8</li>
  <li>O filho à esquerda da raíz tem valor 3 e seus filhos são 1 e 6, e 6 tem 2 filhos, que são 4 e 7.</li>
  <li>O filho à direita da raíz tem valor 13 e seus filhos são 14 e 10.</li>
  <li>1, 4, 7, 10 e 14 são 'folhas', que são nós sem filhos.</li>
</ul>
<br>
A estrutura da árvore binária de busca oferece uma busca eficiente em tempo logarítmico (O(log n)), n sendo o número de elementos da árvore. As buscas dentro da árvore binária acontecem de maneira ordenada e bem estruturada, o que permite operações em um tempo rápido e satisfatório.
<br>

## Classe Elemento

    public class Elemento {
        private String valor;
        private Elemento esquerda;
        private Elemento direita;

    public Elemento(String valor) {
        this.valor = valor;
        this.esquerda = null;
        this.direita = null;
    }
    
Nessa classe será aonde será armazenado o valor do 'Nó', ele possui o atributo 'valor', que é o valor em si guardado dentro do nó, além dos atributos esquerda e direita, que são nós também. Logo após é criado o construtor passando esquerda e direita como null, pois estão vazios no momento de criação do Elemento.

## Classe Árvore

    public Arvore() {
            this.raiz = null;
        }
        
Começamos definindo a raíz da árvore como vazia

### Função Inserir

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

Aqui temos a primeira função para inserir novos valores dentro da árvore. Criamos uma função recursiva que vai inicialmente verificar se a raíz está vazia, se estiver, o valor inserido é armazenado nela. Logo após temos a lógica para inserir valores novos, sempre verificando se o valor a ser inserido é maior ou menor que a raíz, caso for menor, a função chama a si mesma partindo do valor a esquerda da raíz, fazendo com que esse valor a esquerda, que é nulo, seja a "raíz" no momento de execução do programa, e como a primeira parte da lógica implica, se for nulo o vazio é armazenado na raíz, agora teremos o valor da raíz real, e o valor a esquerda da raíz. A mesma lógica é aplicada para caso o valor for maior que o da raíz real.
Nesse código, não há tratativa quanto a valores idênticos que forem inseridos na árvore, o que acontece caso seja inserido um valor igual, é que ele simplesmente é ignorado.

### Função Buscar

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

Esta é a lógica para a busca de elementos dentro da árvore, de novo usamos uma função recursiva que primeiro verifica se o valor da raíz é nula, se for, a árvore está vazia. Após a primeira verificação, o código verifica se o valor sendo procurado é igual ao valor da raíz, se for, retorna true. Após isso a função recursiva passa a ser chamada após a verificação de se o valor é menor ou maior que o valor da raíz, então ela é chamada para o valor menor ou maior que a raíz, até retornar true, o que significa que o valor foi encontrado.


### Função Em Ordem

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

A função Em Ordem funciona chamando a si mesma para os valores a esquerda até não ter nenhum, ela printa os valores menores encontrados em ordem crescente e depois chama a raíz da árvore, e em seguida chama a si mesma novamente para os valores a direita, ou seja os maiores, dessa forma mostrando os valores da árvore em ordem crescente.


### Função Achar Min e Max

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

        private String acharMaxRecursivo(Elemento raiz){
        if(raiz == null){
            throw new IllegalStateException("A árvore está vazia.");
        }

        if(raiz.getDireita() == null){
            return raiz.getValor();
        }
        return acharMaxRecursivo(raiz.getDireita());
    }
    

A função de achar o Min sempre percorre pela esquerda até encontrar o menor valor dentre todos na árvore, e o mesmo vale para a função de achar o maior valor, só que percorrendo pela direita da árvore.

### Função Achar Sucessor

    static Elemento getSucessor(Elemento curr){
        curr = curr.getDireita();
        while (curr != null && curr.getEsquerda() != null){
            curr = curr.getEsquerda();
        }
        return curr;
    }

O sucessor é o menor valor dentre os maiores que a raíz, e precisamos encontrá-lo para criar a função de remover elementos da árvore.

### Função Deletar Elementos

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

A função começa verificando se a raíz é nula, caso seja retorna null. A lógica do programa funciona comparando o valor da raíz com o valor a ser deletado, da mesma forma que já foi feito nas outras funções, isso é feito 
até encontrar o valor a ser removido da árvore. Essa primeira parte do código lida com o valor tendo zero filhos, o que o torna mais fácil de ser removido, porém no else é definido a lógica para caso o nó a ser deletado tenha pelo menos um filho, pegando o valor da direita ou esquerda e substituindo o seu lugar na árvore. Para o caso em que a árvore tem dois filhos, usaremos o seu sucessor para que tome seu lugar na árvore.

## Classe Menu

Essa classe foi criada apenas para criar uma interação com o usuário mais fluída dentro do terminal, sendo possível realizar todas as operações através de um menu bem estruturado.

### Função Menu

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

Aqui temos a lógica inicial que pede a entrada da operação a ser realizada, onde cada opção leva a função respectiva desejada.

### Operação Adicionar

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

O programa pede o nome a ser inserido na árvore e armazena dentro de uma váriavel chamada input, caso a entrada seja 'sair', o programa retorna ao menu de escolha de operação. Após o nome ser inserido na variável input, ela é armazenada diretamente na árvore, e em seguida mostra os nomes já inseridos em ordem.

### Operação Buscar

    public void opBuscar(){
        while (true){
        System.out.println("Pesquisar nome na árvore (ou 'sair' para encerrar.)");
        String input = sc.nextLine().trim();

        if (input.equalsIgnoreCase("sair")){
            break;
        }
            else {
                boolean encontrado = arvore.Buscar(input);
                if(encontrado) {
                    System.out.println("Elemento '" + input + "' encontrado na árvore.");
                }else{
                    System.out.println("Elemento '" + input + "' não encontrado na árvore.");
                }
            }
        }
        
    }

Aqui o usuário insere o nome a ser buscado na árvore, o valor entra numa variável do tipo boolean para verificar se o valor foi achado na árvore, então if verifica se o valor devolvido pela variável foi true ou false, e gera uma mensagem dizendo se o valor foi ou não encontrado na árvore.

### Operação Remover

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

A operação de remoção vai basicamente apenas conter a lógica de inserção de valor a ser removido pelo usuário e chamar a função delElem e emOrdem para mostrar como a árvore ficou após o valor ser removido.








public class ListaDinamica {
    No inicio;

    public ListaDinamica() {
        this.inicio = new No(null);
        System.out.println("Lista dinâmica criada com sucesso!");
    }

    public void adicionarElemento(String elemento) {

        if(inicioEstaVazio()) {
            this.inicio.setConteudo(elemento);
        } else {
            No aux = this.inicio;
            No novoNo = new No(elemento);
            while(aux.getProx() != null) {
                aux = aux.getProx();
            }
            aux.setProx(novoNo);
        }
    }
//    @Override - joão adicionar o override pliss
    public int adicionarVarios(String[] elementos) {
        int quantidadeAdicionada = 0;

        // Lista dinâmica não tem limite de capacidade
        for (int i = 0; i < elementos.length; i++) {
            this.adicionarElemento(elementos[i]);
            quantidadeAdicionada++;
        }

        // "@return Quantidade de elementos que foram realmente adicionados"
        return quantidadeAdicionada;
    }
//    @Override - joão adicionar o override pliss
    public boolean inserir(int indice, String elemento) {
        if (indice < 0) {
            return false;
        }
        // primeira posição
        if (indice == 0) {
            if (this.inicioEstaVazio()) {
                this.inicio.setConteudo(elemento);
            } else {

                No noNovo = new No(this.inicio.getConteudo());
                noNovo.setProx(this.inicio.getProx());
                this.inicio.setConteudo(elemento);
                this.inicio.setProx(noNovo);
            }
            return true;
        }

        No aux = this.inicio;
        int posicao = 0;

        // Simula um índice: indice - 1
        while (aux != null && posicao < indice - 1) {
            aux = aux.getProx();
            posicao++;
        }

        if (aux == null) {
            return false;
        }
        No noNovo= new No(elemento);

        noNovo.setProx(aux.getProx()); // O novo nó mantem a continuação da fila
        aux.setProx(noNovo);           // O nó passado aponta para o nó novo

        return true;
    }
    //    @Override - joão adicionar o override pliss
    public String obter(int indice) {
        if (indice < 0 || inicioEstaVazio()) {
            return null;
        }
        No aux = this.inicio;
        int posicao = 0;

        while (aux != null && posicao < indice) {
            aux = aux.getProx();
            posicao++;
        }
        if (aux == null) {
            return null;
        }
        return aux.getConteudo();
    }

    public void exibir() {
        if(inicioEstaVazio()) {
            System.out.println("Não existem elementos na lista dinâmica.");
        } else {
            No aux = this.inicio;
//            while(aux != null && aux.getConteudo() != null) {
//                System.out.println(aux.getConteudo());
//                aux = aux.getProx();
//            }

            while(aux != null) {
                System.out.println(aux.getConteudo());
                aux = aux.getProx();
            }
            //System.out.println(aux.getConteudo());
        }
    }

    private boolean inicioEstaVazio() {
        if(this.inicio.getConteudo() == null) {
            return true;
        } else {
            return false;
        }
    }

    public void removerElemento(String elemento) {
        if(inicioEstaVazio()) {
            System.out.println("Não há elementos a serem removidos.");
        } else {
            if(procurarElemento(elemento)) {
                //remover primeiro elemento isolado
                if(this.inicio.getProx() == null) {
                    System.out.println("Elemento + " + elemento + " removido!");
                    this.inicio.setConteudo(null);
                }
                //remover qualquer nó conectado
                else if(this.inicio.getProx() != null) {
                    No aux = this.inicio;
                    while(aux != null) {
                        if (this.inicio.getConteudo().equals(elemento)) {
                            System.out.println("Elemento " + elemento + " removido!");
                            this.inicio = this.inicio.getProx();
                            return;
                        } else if(aux.getProx().getConteudo().equals(elemento)) {
                            System.out.println("Elemento + " + elemento + " removido!");
                            aux.setProx(aux.getProx().getProx());
                            return;
                        }
                        aux = aux.getProx();
                    }
                }
            }
        }
    }

    public boolean procurarElemento(String elemento) {
        if(inicioEstaVazio()) {
            System.out.println("Não há elementos a serem procurados.");
        } else {
            No aux = this.inicio;
            while(aux != null) {
                if(aux.getConteudo().equals(elemento)) {
                    System.out.println("Elemento " + elemento + " encontrado!");
                    return true;
                }
                aux = aux.getProx();
            }
            System.out.println("Elemento " + elemento + " não existe na lista.");
        }
        return false;
    }
}

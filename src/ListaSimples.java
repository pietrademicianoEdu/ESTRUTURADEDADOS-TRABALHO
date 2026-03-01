    public class ListaSimples {
        String [] lista;
        public ListaSimples(int tamanho) {
            this.lista = new String[tamanho];
            System.out.println("Lista criada com sucesso! Existem " + tamanho + " posições disponíveis.");
        }

        public void adicionarElemento(String elemento) {
            if(!this.estaCheia()) {
                this.lista[encontrarPosicao()] = elemento;
                System.out.println("Elemento " + elemento + " adicionado com sucesso!");
            }
        }
//        @Override - joão adicionar o override depois, por favor
        public int adicionarVarios(String[] elementos) {
            int quantidadeAdicionada = 0; // Armazena quantos deram para adicionar

            // percorre cada palavra do vetor
            for (int i = 0; i < elementos.length; i++) {
                // Se a lista não esta cheia, ele adiciona a palavra
                if (!this.estaCheia()) {
                    this.adicionarElemento(elementos[i]);
                    quantidadeAdicionada++;
                } else {
                    break;
                }
            }
            return quantidadeAdicionada;
        }
//        @Override - joão adicionar o override depois, por favor
        public boolean inserir(int indice, String elemento) {
            if (indice < 0 || indice >= this.lista.length) {
                return false;
            }
            if (this.estaCheia()) {
                return false;
            }
            for (int i = this.lista.length - 1; i > indice; i--) {
                this.lista[i] = this.lista[i - 1];
            }
            this.lista[indice] = elemento;
            return true;
        }
//         @Override - joão adicionar o override depois, por favor
        public String obter(int indice) {
            if (indice < 0 || indice >= this.lista.length) {

                return null;
            }
            return this.lista[indice];
        }

        public boolean estaCheia() {
            for (int i = 0; i < this.lista.length; i++) {
                if(this.lista[i] == null) {
                    return false;
                }
            }
            System.out.println("Não há espaço na lista!");
            return true;
        }

        public boolean estaVazia() {
            for (int i = 0; i < this.lista.length; i++) {
                if(this.lista[i] != null) {
                    return false;
                }
            }
            return true;
        }

        private int encontrarPosicao() {
            int i;
            for (i = 0; i < this.lista.length; i++) {
                if(this.lista[i] == null) {
                   break;
                }
            }
            return i;
        }

        public void exibirElementos() {
            for (int i = 0; i < this.lista.length; i++) {
                System.out.println("Lista[" + i + "] = " + this.lista[i]);
            }
        }

        public void removerElemento(String elemento) {
            boolean removido = false;
            if(!estaVazia()) {
                for (int i = 0; i < this.lista.length; i++) {
                    if(this.lista[i] != null && this.lista[i].equals(elemento)) {
                        this.lista[i] = null;
                        removido = true;
                    }
                }
            }
            if(removido) {
                System.out.println("O elemento " + elemento + " foi removido com sucesso!");
            } else {
                System.out.println("O elemento " + elemento + " não existe na lista.");
            }
        }

        public void buscarElemento(String elemento) {
            boolean encontrado = false;
            if(!estaVazia()) {
                for (int i = 0; i < this.lista.length; i++) {
                    if(this.lista[i] != null && this.lista[i].equals(elemento)) {
                        encontrado = true;
                    }
                }
            }
            if(encontrado) {
                System.out.println("O elemento " + elemento + " existe na lista!");
            } else {
                System.out.println("O elemento " + elemento + " não existe na lista.");
            }
        }

    }

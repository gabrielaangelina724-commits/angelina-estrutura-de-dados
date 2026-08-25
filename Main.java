class No {
    int chave;
    No esquerda;
    No direita;

    public No(int chave) {
        this.chave = chave;
        this.esquerda = null;
        this.direita = null;
    }
}

class BST {
    private No raiz;

    // Insere uma chave na árvore
    public void inserir(int chave) {
        raiz = inserir(raiz, chave);
    }

    private No inserir(No no, int chave) {
        if (no == null) {
            return new No(chave);
        }

        if (chave < no.chave) {
            no.esquerda = inserir(no.esquerda, chave);
        } else if (chave > no.chave) {
            no.direita = inserir(no.direita, chave);
        }

        return no;
    }

    // Busca uma chave na árvore
    public boolean buscar(int chave) {
        return buscar(raiz, chave);
    }

    private boolean buscar(No no, int chave) {
        if (no == null) {
            return false;
        }

        if (chave == no.chave) {
            return true;
        }

        if (chave < no.chave) {
            return buscar(no.esquerda, chave);
        }

        return buscar(no.direita, chave);
    }

    // Imprime em ordem crescente
    public void emOrdem() {
        emOrdem(raiz);
        System.out.println();
    }

    private void emOrdem(No no) {
        if (no != null) {
            emOrdem(no.esquerda);
            System.out.print(no.chave + " ");
            emOrdem(no.direita);
        }
    }

    // Conta o número de nós
    public int contarNos() {
        return contarNos(raiz);
    }

    private int contarNos(No no) {
        if (no == null) {
            return 0;
        }

        return 1 + contarNos(no.esquerda) + contarNos(no.direita);
    }
}

public class Main {
    public static void main(String[] args) {

        BST arvore = new BST();

        int[] chaves = {45, 25, 65, 15, 35, 55, 75};

        for (int chave : chaves) {
            arvore.inserir(chave);
        }

        System.out.print("Arvore em ordem crescente: ");
        arvore.emOrdem();

        System.out.println("Buscar 35: " + arvore.buscar(35));
        System.out.println("Buscar 100: " + arvore.buscar(100));

        System.out.println("Quantidade de nos: " + arvore.contarNos());
    }
}

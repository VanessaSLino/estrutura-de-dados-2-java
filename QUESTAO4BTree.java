/**
 * Função: Árvore B.
 * Autor: Vanessa Lino
 * Data: 27/11/2025
 * Observações: Árvore multivias com divisão de nós. Imprime a estrutura final por níveis.
 */

class NodeBTree {
    int n;
    int[] keys;
    NodeBTree[] children;
    boolean leaf;

    public NodeBTree(int t) {
        this.keys = new int[2 * t - 1]; 
        this.children = new NodeBTree[2 * t]; 
        this.leaf = true;
        this.n = 0;
    }
}

public class QUESTAO4BTree {
    private NodeBTree root;
    private int T;

    public QUESTAO4BTree(int t) {
        this.root = null;
        this.T = t;
    }

    public void insert(int k) {
        if (root == null) {
            root = new NodeBTree(T);
            root.keys[0] = k;
            root.n = 1;
        } else {
            if (root.n == 2 * T - 1) {
                NodeBTree s = new NodeBTree(T);
                s.leaf = false;
                s.children[0] = root;
                splitChild(s, 0, root);

                int i = 0;
                if (s.keys[0] < k) {
                    i++;
                }
                insertNonFull(s.children[i], k);
                root = s;
            } else {
                insertNonFull(root, k);
            }
        }
    }

    private void insertNonFull(NodeBTree x, int k) {
        int i = x.n - 1;

        if (x.leaf) {
            while (i >= 0 && x.keys[i] > k) {
                x.keys[i + 1] = x.keys[i];
                i--;
            }
            x.keys[i + 1] = k;
            x.n = x.n + 1;
        } else {
            while (i >= 0 && x.keys[i] > k) {
                i--;
            }
            i++;
            if (x.children[i].n == 2 * T - 1) {
                splitChild(x, i, x.children[i]);
                if (x.keys[i] < k) {
                    i++;
                }
            }
            insertNonFull(x.children[i], k);
        }
    }

    private void splitChild(NodeBTree x, int i, NodeBTree y) {
        NodeBTree z = new NodeBTree(T);
        z.leaf = y.leaf;
        z.n = T - 1;

        for (int j = 0; j < T - 1; j++) {
            z.keys[j] = y.keys[j + T];
        }

        if (!y.leaf) {
            for (int j = 0; j < T; j++) {
                z.children[j] = y.children[j + T];
            }
        }

        y.n = T - 1;

        for (int j = x.n; j >= i + 1; j--) {
            x.children[j + 1] = x.children[j];
        }
        x.children[i + 1] = z;

        for (int j = x.n - 1; j >= i; j--) {
            x.keys[j + 1] = x.keys[j];
        }
        x.keys[i] = y.keys[T - 1];
        x.n = x.n + 1;
    }

    public void printTree() {
        printTreeHelper(root, 0);
    }

    private void printTreeHelper(NodeBTree x, int level) {
        if (x != null) {
            System.out.print("Nivel " + level + ": [ ");
            for (int i = 0; i < x.n; i++) {
                System.out.print(x.keys[i] + " ");
            }
            System.out.println("]");
            
            if (!x.leaf) {
                for (int i = 0; i <= x.n; i++) {
                    printTreeHelper(x.children[i], level + 1);
                }
            }
        }
    }

    public static void main(String[] args) {
        QUESTAO4BTree tree = new QUESTAO4BTree(2);

        int[] valores = {10, 20, 5, 6, 12, 30, 7, 17};

        System.out.println("--- Execucao QUESTAO 4 (Arvore B) ---");
        
        for (int valor : valores) {
            System.out.println("Inserindo: " + valor);
            tree.insert(valor);
        }

        System.out.println("\n--- Resultado Final da Arvore ---");
        tree.printTree();
    }
}
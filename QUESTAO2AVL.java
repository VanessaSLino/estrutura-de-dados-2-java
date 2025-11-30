/**
 * Função: Árvore AVL.
 * Autor: Vanessa Lino
 * Data: 26/11/2025
 * Observações: Usa rotações simples e duplas. Testado com a sequência: 10, 5, 15, 3, 8, 12, 18.
 */

class NodeAVL {
    int key, height;
    NodeAVL left, right;

    NodeAVL(int d) {
        key = d;
        height = 1; 
    }
}

public class QUESTAO2AVL { 

    NodeAVL root;

    int height(NodeAVL N) {
        if (N == null) return 0;
        return N.height;
    }

    int max(int a, int b) {
        return (a > b) ? a : b;
    }

    NodeAVL rightRotate(NodeAVL y) {
        NodeAVL x = y.left;
        NodeAVL T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = max(height(y.left), height(y.right)) + 1;
        x.height = max(height(x.left), height(x.right)) + 1;

        return x;
    }

    NodeAVL leftRotate(NodeAVL x) {
        NodeAVL y = x.right;
        NodeAVL T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = max(height(x.left), height(x.right)) + 1;
        y.height = max(height(y.left), height(y.right)) + 1;

        return y;
    }

    int getBalance(NodeAVL N) {
        if (N == null) return 0;
        return height(N.left) - height(N.right);
    }

    NodeAVL insert(NodeAVL node, int key) {
        if (node == null)
            return (new NodeAVL(key));

        if (key < node.key)
            node.left = insert(node.left, key);
        else if (key > node.key)
            node.right = insert(node.right, key);
        else 
            return node;

        node.height = 1 + max(height(node.left), height(node.right));

        int balance = getBalance(node);

        if (balance > 1 && key < node.left.key)
            return rightRotate(node);

        if (balance < -1 && key > node.right.key)
            return leftRotate(node);

        if (balance > 1 && key > node.left.key) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        if (balance < -1 && key < node.right.key) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    void inOrder(NodeAVL node) {
        if (node != null) {
            inOrder(node.left);
            System.out.print(node.key + " ");
            inOrder(node.right);
        }
    }

    public static void main(String[] args) {
        QUESTAO2AVL tree = new QUESTAO2AVL();
        
        int[] valores = {10, 5, 15, 3, 8, 12, 18};

        System.out.println("--- Execucao QUESTAO 2 (AVL) ---");
        
        for (int valor : valores) {
            tree.root = tree.insert(tree.root, valor);
            System.out.print("Inseriu " + valor + " -> In-order: ");
            tree.inOrder(tree.root);
            System.out.println(); 
        }
    }
}
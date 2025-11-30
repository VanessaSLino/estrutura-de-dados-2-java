/**
 * Função: Árvore Rubro-Negra.
 * Autor: Vanessa Lino
 * Data: 27/11/2025
 * Observações: Inserção com cor e rotação. Exibe (R) ou (B) ao lado de cada valor.
 */

class NodeRB {
    int data;
    NodeRB parent;
    NodeRB left;
    NodeRB right;
    boolean color;

    public NodeRB(int data) {
        this.data = data;
    }
}

public class QUESTAO3RB {
    private NodeRB root;
    private NodeRB TNULL;

    private final boolean RED = true;
    private final boolean BLACK = false;

    public QUESTAO3RB() {
        TNULL = new NodeRB(0);
        TNULL.color = BLACK;
        TNULL.left = null;
        TNULL.right = null;
        root = TNULL;
    }

    private void leftRotate(NodeRB x) {
        NodeRB y = x.right;
        x.right = y.left;
        if (y.left != TNULL) {
            y.left.parent = x;
        }
        y.parent = x.parent;
        if (x.parent == null) {
            root = y;
        } else if (x == x.parent.left) {
            x.parent.left = y;
        } else {
            x.parent.right = y;
        }
        y.left = x;
        x.parent = y;
    }

    private void rightRotate(NodeRB x) {
        NodeRB y = x.left;
        x.left = y.right;
        if (y.right != TNULL) {
            y.right.parent = x;
        }
        y.parent = x.parent;
        if (x.parent == null) {
            root = y;
        } else if (x == x.parent.right) {
            x.parent.right = y;
        } else {
            x.parent.left = y;
        }
        y.right = x;
        x.parent = y;
    }

    private void fixInsert(NodeRB k) {
        NodeRB u;
        while (k.parent.color == RED) {
            if (k.parent == k.parent.parent.right) {
                u = k.parent.parent.left;
                if (u.color == RED) {
                    u.color = BLACK;
                    k.parent.color = BLACK;
                    k.parent.parent.color = RED;
                    k = k.parent.parent;
                } else {
                    if (k == k.parent.left) {
                        k = k.parent;
                        rightRotate(k);
                    }
                    k.parent.color = BLACK;
                    k.parent.parent.color = RED;
                    leftRotate(k.parent.parent);
                }
            } else {
                u = k.parent.parent.right;
                if (u.color == RED) {
                    u.color = BLACK;
                    k.parent.color = BLACK;
                    k.parent.parent.color = RED;
                    k = k.parent.parent;
                } else {
                    if (k == k.parent.right) {
                        k = k.parent;
                        leftRotate(k);
                    }
                    k.parent.color = BLACK;
                    k.parent.parent.color = RED;
                    rightRotate(k.parent.parent);
                }
            }
            if (k == root) {
                break;
            }
        }
        root.color = BLACK;
    }

    public void insert(int key) {
        NodeRB node = new NodeRB(key);
        node.parent = null;
        node.data = key;
        node.left = TNULL;
        node.right = TNULL;
        node.color = RED;

        NodeRB y = null;
        NodeRB x = root;

        while (x != TNULL) {
            y = x;
            if (node.data < x.data) {
                x = x.left;
            } else {
                x = x.right;
            }
        }

        node.parent = y;
        if (y == null) {
            root = node;
        } else if (node.data < y.data) {
            y.left = node;
        } else {
            y.right = node;
        }

        if (node.parent == null) {
            node.color = BLACK;
            return;
        }

        if (node.parent.parent == null) {
            return;
        }

        fixInsert(node);
    }

    public void inOrder() {
        inOrderHelper(this.root);
    }

    private void inOrderHelper(NodeRB node) {
        if (node != TNULL) {
            inOrderHelper(node.left);
            String cor = node.color == RED ? "R" : "B";
            System.out.print(node.data + "(" + cor + ") ");
            inOrderHelper(node.right);
        }
    }

    public static void main(String[] args) {
        QUESTAO3RB tree = new QUESTAO3RB();
        int[] valores = {8, 4, 12, 2, 6, 10, 14};

        System.out.println("--- Execucao QUESTAO 3 (Rubro-Negra) ---");
        System.out.println("Legenda: (R) = Red/Vermelho | (B) = Black/Preto\n");

        for (int valor : valores) {
            tree.insert(valor);
            System.out.print("Inseriu " + valor + " -> In-order: ");
            tree.inOrder();
            System.out.println();
        }
    }
}
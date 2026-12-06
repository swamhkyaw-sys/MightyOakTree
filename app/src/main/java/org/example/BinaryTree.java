
package org.example;

public class BinaryTree {

    private Node root;

    public BinaryTree(Squirrel squirrel) {
        root = new Node(squirrel);
    }

    public Node getRoot() {
        return root;
    }

    public void traverse() {
        printNodes(root);
    }

    private void printNodes(Node current) {
        if ( current != null ) {
            System.out.println(current.getSquirrel().getName());
            printNodes(current.left());
            printNodes(current.right());
        }
    }
}


package org.example;

public class Node {

    private Squirrel squirrel;
    private Node leftChild;
    private Node rightChild;

    public Node(Squirrel squirrel) {
        this.squirrel = squirrel;
        leftChild = null;
        rightChild = null;
    }

    public Squirrel getSquirrel() {
        return squirrel;
    }

    public void set_left(Node child) {
        leftChild = child;
    }

    public void set_right(Node child) {
        rightChild = child;
    }

    public Node left() {
        return leftChild;
    }

    public Node right() {
        return rightChild;
    }
}


package org.example;

public class App {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree(new Squirrel("Cheeks"));
        Node root = tree.getRoot();

        Node nodeTwo = new Node(new Squirrel("Squeaks"));
        Node nodeThree = new Node(new Squirrel("Mr. Fluffy Butt"));
        Node nodeFour = new Node(new Squirrel("Acorn"));
        Node nodeFive = new Node(new Squirrel("Nutmeg"));

        root.set_left(nodeTwo);
        root.set_right(nodeThree);
        nodeTwo.set_left(nodeFour);
        nodeThree.set_right(nodeFive);

        System.out.println("Root : " + root.getSquirrel().getName());
        System.out.println("Left child : " + root.left().getSquirrel().getName());
        System.out.println("Right child : " + root.right().getSquirrel().getName());

        System.out.println();
        System.out.println("Tree traversal from root to leaves:");

        tree.traverse();
    }
}

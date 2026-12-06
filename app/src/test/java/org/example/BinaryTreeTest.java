
package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class BinaryTreeTest {

    @Test
    void testSquirrelName() {
        Squirrel squirrel = new Squirrel("Cheeks");

        assertEquals("Cheeks" , squirrel.getName());
    }

    @Test
    void testNodeStoresSquirrel() {
        Squirrel squirrel = new Squirrel("Squeaks");
        Node node = new Node(squirrel);

        assertSame(squirrel , node.getSquirrel());
    }

    @Test
    void testNewNodeHasNoChildren() {
        Node node = new Node(new Squirrel("Cheeks"));

        assertNull(node.left());
        assertNull(node.right());
    }

    @Test
    void testSetLeftChild() {
        Node root = new Node(new Squirrel("Cheeks"));
        Node child = new Node(new Squirrel("Squeaks"));

        root.set_left(child);

        assertSame(child , root.left());
        assertNull(root.right());
    }

    @Test
    void testSetRightChild() {
        Node root = new Node(new Squirrel("Cheeks"));
        Node child = new Node(new Squirrel("Acorn"));

        root.set_right(child);

        assertSame(child , root.right());
        assertNull(root.left());
    }

    @Test
    void testBothChildren() {
        Node root = new Node(new Squirrel("Cheeks"));
        Node left = new Node(new Squirrel("Squeaks"));
        Node right = new Node(new Squirrel("Nutmeg"));

        root.set_left(left);
        root.set_right(right);

        assertSame(left , root.left());
        assertSame(right , root.right());
    }

    @Test
    void testLeftAndRightDifferent() {
        Node root = new Node(new Squirrel("Cheeks"));

        root.set_left(new Node(new Squirrel("Squeaks")));
        root.set_right(new Node(new Squirrel("Nutmeg")));

        assertNotSame(root.left() , root.right());
    }

    @Test
    void testMultipleLevels() {
        Node root = new Node(new Squirrel("Cheeks"));
        Node left = new Node(new Squirrel("Squeaks"));
        Node leaf = new Node(new Squirrel("Acorn"));

        root.set_left(left);
        left.set_left(leaf);

        assertSame(leaf , root.left().left());
        assertEquals("Acorn" , root.left().left().getSquirrel().getName());
    }

    @Test
    void testReplaceChild() {
        Node root = new Node(new Squirrel("Cheeks"));
        Node first = new Node(new Squirrel("Squeaks"));
        Node second = new Node(new Squirrel("Acorn"));

        root.set_left(first);
        root.set_left(second);

        assertSame(second , root.left());
    }

    @Test
    void testGetRoot() {
        BinaryTree tree = new BinaryTree(new Squirrel("Cheeks"));

        assertEquals("Cheeks" , tree.getRoot().getSquirrel().getName());
        assertNull(tree.getRoot().left());
    }

    @Test
    void testTreeTraversal() {
        BinaryTree tree = new BinaryTree(new Squirrel("Cheeks"));
        Node root = tree.getRoot();

        root.set_left(new Node(new Squirrel("Squeaks")));
        root.set_right(new Node(new Squirrel("Acorn")));

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;

        try {
            System.setOut(new PrintStream(output));
            tree.traverse();
        }
        finally {
            System.setOut(original);
        }

        String expected = "Cheeks" + System.lineSeparator()
                + "Squeaks" + System.lineSeparator()
                + "Acorn" + System.lineSeparator();

        assertEquals(expected , output.toString());
    }
}

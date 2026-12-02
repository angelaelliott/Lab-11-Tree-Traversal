import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class BSTRangeTest {

    private BST<Integer> buildLabTree() {
        BST<Integer> tree = new BST<Integer>();
        int[] values = {50, 25, 80, 10, 30, 60, 90, 15, 70, 95};
        for (int v : values) {
            tree.insert(v);
        }
        return tree;
    }

    @Test
    void testLabExample() {
        BST<Integer> tree = buildLabTree();
        ArrayList<Integer> expected = new ArrayList<Integer>(Arrays.asList(50, 60, 70));
        assertEquals(expected, tree.getValuesInRange(35, 75));
    }

    @Test
    void testEmptyTree() {
        BST<Integer> tree = new BST<Integer>();
        assertTrue(tree.getValuesInRange(0, 100).isEmpty());
    }

    @Test
    void testNoValuesInRange() {
        BST<Integer> tree = buildLabTree();
        assertTrue(tree.getValuesInRange(31, 49).isEmpty());
    }

    @Test
    void testBoundsNotIncluded() {
        BST<Integer> tree = buildLabTree();
        ArrayList<Integer> expected = new ArrayList<Integer>(Arrays.asList(30, 50, 60, 70));
        assertEquals(expected, tree.getValuesInRange(25, 80));
    }

    @Test
    void testWholeTree() {
        BST<Integer> tree = buildLabTree();
        ArrayList<Integer> expected = new ArrayList<Integer>(Arrays.asList(10, 15, 25, 30, 50, 60, 70, 80, 90, 95));
        assertEquals(expected, tree.getValuesInRange(0, 100));
    }
}

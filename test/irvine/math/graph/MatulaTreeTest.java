package irvine.math.graph;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class MatulaTreeTest extends TestCase {

  public void testSingle() {
    final MatulaTree tree = new MatulaTree(1);
    assertTrue(tree.root().isLeaf());
    assertEquals(0, tree.root().degree());
    assertEquals(0, tree.diameter());
  }

  public void testRepeatedBranch() {
    // 18 = 2 * 3^2 gives a leaf and two paths of length two.
    final MatulaTree tree = new MatulaTree(18);
    assertEquals(6, tree.size());
    assertEquals(3, tree.leaves());
    assertEquals(3, tree.internal());
    assertEquals(2, tree.height());
    assertEquals(1, tree.root().escape());
    assertEquals(4, tree.diameter());
    assertEquals(15, tree.distances().count());
    assertEquals(10, tree.distances(MatulaTree.Node::isLeaf).sum());
    assertEquals(2, tree.nodes().filter(v -> v.number() == 2).count());
  }
}

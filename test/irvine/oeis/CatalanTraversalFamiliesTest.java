package irvine.oeis;

import irvine.oeis.a122.A122303;
import irvine.oeis.a122.A122304;
import irvine.oeis.a122.A122341;
import irvine.oeis.a122.A122342;
import irvine.oeis.a130.A130341;
import irvine.oeis.a130.A130342;
import junit.framework.TestCase;

/**
 * Check the inverse traversal pairs on complete size classes of Catalan trees.
 * @author Gregory Morse
 */
public class CatalanTraversalFamiliesTest extends TestCase {

  private static void assertInverse(final Sequence forward, final Sequence backward) {
    // All trees with at most six opening nodes, including the empty tree.
    final int[] f = new int[197];
    final int[] g = new int[f.length];
    for (int k = 0; k < f.length; ++k) {
      f[k] = forward.next().intValueExact();
      g[k] = backward.next().intValueExact();
    }
    for (int k = 0; k < f.length; ++k) {
      assertEquals(k, g[f[k]]);
      assertEquals(k, f[g[k]]);
    }
  }

  public void testBinaryTraversals() {
    assertInverse(new A122341(), new A122342());
  }

  public void testRightBranchTraversals() {
    assertInverse(new A130341(), new A130342());
  }

  public void testOrderedTreeTraversals() {
    assertInverse(new A122303(), new A122304());
  }
}

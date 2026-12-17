package irvine.oeis.a209;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A209382Test extends TestCase {

  public void testStripes() {
    final BlockConstraintArray sums = new BlockConstraintArray(1, 2, 2, 3, Rule.DISTINCT_EDGE_SUMS, false, 4);
    final BlockConstraintArray differences = new BlockConstraintArray(1, 2, 2, 3, Rule.DISTINCT_EDGE_DIFFERENCES, false, 4);
    final A209382 s = new A209382();
    final A209727 d = new A209727();
    for (int n = 1; n <= 6; ++n) {
      for (int k = 1; k <= 6; ++k) {
        assertEquals(sums.matrixElement(n + 1, k + 1), s.matrixElement(n, k).multiply(4));
        assertEquals(differences.matrixElement(n + 1, k + 1), d.matrixElement(n, k).multiply(4));
      }
    }
  }
}

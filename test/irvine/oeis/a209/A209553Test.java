package irvine.oeis.a209;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A209553Test extends TestCase {

  public void testParityReduction() {
    final BlockConstraintArray direct = new BlockConstraintArray(1, 2, 2, 4, Rule.DISTINCT_EDGE_DIFFERENCES, false, 2);
    final A209553 reduced = new A209553();
    for (int n = 2; n <= 6; ++n) {
      for (int k = 2; k <= 6; ++k) {
        assertEquals(direct.matrixElement(n, k), reduced.matrixElement(n, k).multiply(4));
      }
    }
  }
}

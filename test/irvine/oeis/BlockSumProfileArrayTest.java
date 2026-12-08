package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for block-sum counting by equivalent consecutive sums.
 * @author Gregory Morse
 */
public class BlockSumProfileArrayTest extends TestCase {

  public void testProfiles() {
    for (final int[] rule : new int[][] {{1, 2, 3, 4, 5, 6, 7}, {2, 3, 5, 7}, {4}, {}}) {
      final BlockSumProfileArray array = new BlockSumProfileArray(3, rule);
      final BlockConstraintArray independent = new BlockConstraintArray(1, 2, 2, 3, BlockConstraintArray.Rule.SUM, false, rule);
      for (int w = 2; w <= 5; ++w) {
        for (final int h : new int[] {2, 3, 12, 27}) {
          assertEquals(independent.matrixElement(h, w), array.matrixElement(w, h));
        }
      }
    }
  }

  public void testUnconstrained() {
    final BlockSumProfileArray array = new BlockSumProfileArray(3, 0, 1, 2, 3, 4, 5, 6, 7, 8);
    assertEquals(Z.THREE.pow(900), array.matrixElement(30, 30));
  }
}

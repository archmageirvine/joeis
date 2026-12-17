package irvine.oeis.array;

import irvine.oeis.LocalLineSumArray;
import junit.framework.TestCase;

/**
 * Compare sparse strip joins with the general three-cell line-sum transfer.
 * @author Gregory Morse
 */
public class SparseLineSumArrayTest extends TestCase {

  public void testStrips() {
    for (final int[] r : new int[][] {{2, 15, 15, 15, 15}, {3, 119, 92, 63, 23}, {4, 172, 851, 172, 851}}) {
      final LocalLineSumArray direct = new LocalLineSumArray(1, 1, 1, r[0], r[1], r[2], r[3], r[4]);
      final SparseLineSumArray sparse = new SparseLineSumArray(r[0], r[1], r[2], r[3], r[4]);
      for (int n = 1; n <= 3; ++n) {
        for (int k = 1; k <= 3; ++k) {
          assertEquals(direct.matrixElement(n + 2, k + 2), sparse.matrixElement(n, k));
        }
      }
    }
  }
}

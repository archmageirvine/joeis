package irvine.oeis;

import junit.framework.TestCase;

/**
 * Tests the sparse and literal row transfers on the same small rectangles.
 * @author Gregory Morse
 */
public class SparseLocalLineSumArrayTest extends TestCase {

  private void check(final int alphabet, final int h, final int v, final int d, final int a) {
    final LocalLineSumArray rows = new LocalLineSumArray(1, 3, 3, alphabet, h, v, d, a);
    final LocalLineSumArray sparse = new SparseLocalLineSumArray(1, 3, 3, alphabet, h, v, d, a);
    for (final int[] dimensions : new int[][] {{2, 5}, {3, 3}, {3, 4}, {3, 5}, {4, 3}, {5, 3}, {4, 4}}) {
      assertEquals(rows.matrixElement(dimensions[0], dimensions[1]), sparse.matrixElement(dimensions[0], dimensions[1]));
    }
  }

  public void testBinary() {
    check(2, 0b1111, 0b0111, 0b1011, 0b0110);
  }

  public void testTernary() {
    check(3, 0b0101111, 0b1011111, 0b1100111, 0b1011101);
  }

  public void testQuaternary() {
    check(4, 0b1001011011, 0b0110110101, 0b1111000011, 0b1101010101);
  }
}

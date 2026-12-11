package irvine.oeis.triangle;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for column products and factorial scaling.
 * @author Gregory Morse
 */
public class ColumnProductArrayTest extends TestCase {

  public void testDistinctAndUnrestrictedPartitions() {
    final ColumnProductArray distinct = new ColumnProductArray(0, ColumnProductArray.Weight.LINEAR, false, 1, false, false);
    final ColumnProductArray unrestricted = new ColumnProductArray(0, ColumnProductArray.Weight.LINEAR, true, -1, false, false);
    final long[] d = {1, 1, 1, 2, 2, 3};
    final long[] p = {1, 1, 2, 3, 5, 7};
    for (int n = 0; n < p.length; ++n) {
      assertEquals(Z.valueOf(d[n]), distinct.matrixElement(n, 1));
      assertEquals(Z.valueOf(p[n]), unrestricted.matrixElement(n, 1));
    }
  }

  public void testExponentialOddFactors() {
    final ColumnProductArray seq = new ColumnProductArray(0, ColumnProductArray.Weight.INVERSE_FACTORIAL, false, 1, true, true);
    assertEquals(Z.ZERO, seq.matrixElement(2, 1));
    assertEquals(Z.SIX, seq.matrixElement(3, 1));
    assertEquals(Z.valueOf(24), seq.matrixElement(4, 1));
    assertEquals(Z.ONE, seq.matrixElement(2, 2));
  }
}

package irvine.oeis.triangle;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test column series against binomial and geometric expansions.
 * @author Gregory Morse
 */
public class ColumnSeriesArrayTest extends TestCase {

  public void testCentral() {
    final ColumnSeriesArray t = new ColumnSeriesArray(0, k -> ColumnSeriesArray.inverseRoot(-4, 0));
    for (int n = 0; n <= 50; ++n) {
      assertEquals(Binomial.binomial(2 * n, n), t.matrixElement(n, 0));
    }
  }

  public void testGeometric() {
    final ColumnSeriesArray t = new ColumnSeriesArray(1, k -> ColumnSeriesArray.RING.inverse(ColumnSeriesArray.quadratic(-k, 0)));
    for (int d = 0; d < 15; ++d) {
      for (int n = 0; n <= d; ++n) {
        assertEquals(Z.valueOf(d + 1 - n).pow(n), t.next());
      }
    }
  }
}

package irvine.oeis.a210;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for the face/vertex c-net formula.
 * @author Gregory Morse
 */
public class A210252Test extends TestCase {

  private static Z doubleSum(final int m, final int n) {
    Z sum = Z.ZERO;
    for (int i = 0; i < m; ++i) {
      for (int j = 0; j < n; ++j) {
        final Z a = Binomial.binomial(2L * n, m - i - 1).multiply(Binomial.binomial(2L * m, n - j - 1));
        final Z b = Binomial.binomial(2L * n - 1, m - i - 2).multiply(Binomial.binomial(2L * m - 1, n - j - 2));
        sum = sum.signedAdd(((i + j) & 1) == 1, a.subtract(b.shiftLeft(2)).multiply(Binomial.multinomial(i + j + 2, i, j, 2)));
      }
    }
    return sum;
  }

  public void testCoefficientExtraction() {
    for (int n = 3; n <= 17; ++n) {
      for (int m = (n + 2) / 2 + 1; m <= n; ++m) {
        assertEquals(doubleSum(m, n), A210252.qStar(m, n));
        assertEquals(doubleSum(n, m), A210252.qStar(m, n));
      }
    }
  }
}

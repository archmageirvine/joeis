package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a103.A103728;
import irvine.oeis.a160.A160870;
import irvine.oeis.a382.A382881;
import irvine.oeis.a382.A382883;
import irvine.oeis.a382.A382944;
import junit.framework.TestCase;

/**
 * Independently check the valuation inverse and the sublattice convolution.
 * @author Gregory Morse
 */
public class ValuationCompanionTest extends TestCase {

  public void testInverse() {
    final A382944 valuation = new A382944();
    final A382881 inverse = new A382881();
    final A382883 companion = new A382883();
    for (int n = 0; n <= 120; ++n) {
      for (int k = 0; k <= n; ++k) {
        valuation.next();
        inverse.next();
        Z sum = Z.ZERO;
        for (int j = k; j <= n; ++j) {
          sum = sum.add(valuation.get(n, j).multiply(inverse.get(j, k)));
        }
        assertEquals(n == k ? Z.ONE : Z.ZERO, sum);
      }
      if (n > 0) {
        assertEquals(inverse.get(n, 1), companion.a(n));
      }
    }
  }

  public void testSublattices() {
    final int max = 60;
    final Z[][] f = new Z[8][max + 1];
    final A160870 actual = new A160870();
    for (int k = 1; k < f.length; ++k) {
      for (int n = 1; n <= max; ++n) {
        Z sum = Z.ONE;
        if (k > 1) {
          sum = Z.ZERO;
          for (int d = 1; d <= n; ++d) {
            if (n % d == 0) {
              sum = sum.add(f[k - 1][n / d].multiply(Z.valueOf(d).pow(k - 1)));
            }
          }
        }
        f[k][n] = sum;
        assertEquals(sum, actual.matrixElement(n, k));
      }
    }
  }

  public void testNecklaceCoefficients() {
    final Sequence actual = new A103728();
    for (final int p : new int[] {2, 3, 5, 7, 11, 13, 17}) {
      final long[] poly = new long[p];
      poly[0] = 1;
      for (int j = 1; j < p; ++j) {
        for (int k = j; k >= 1; --k) {
          poly[k] -= poly[k - 1];
        }
      }
      for (final long c : poly) {
        assertEquals((1 + (p - 1) * c) / p, actual.next().longValueExact());
      }
    }
  }
}

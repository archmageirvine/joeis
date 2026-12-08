package irvine.oeis;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.transform.HyperbinomialTransformTerms;
import irvine.oeis.triangle.PolynomialDifferenceTriangle;
import irvine.oeis.triangle.PolynomialDifferenceTriangle.Family;

import junit.framework.TestCase;

/**
 * Independent checks of iterated hyperbinomial transforms and polynomial differences.
 * @author Gregory Morse
 */
public class BinomialFollowupFamiliesTest extends TestCase {

  public void testIteratedKernel() {
    Z[] row = new Z[16];
    for (int n = 0; n < row.length; ++n) {
      row[n] = n == 0 ? Z.ONE : Z.ZERO;
    }
    for (int m = 0; m <= 5; ++m) {
      final Z[] next = new Z[row.length];
      for (int n = 0; n < row.length; ++n) {
        assertEquals(row[n], HyperbinomialTransformTerms.kernel(n, m));
        Z sum = row[n];
        for (int k = 1; k <= n; ++k) {
          sum = sum.add(Binomial.binomial(n, k).multiply(Z.valueOf(k + 1).pow(k - 1)).multiply(row[n - k]));
        }
        next[n] = sum;
      }
      row = next;
    }
  }

  private static Z evaluate(final int n, final int x, final long shift, final Z constant, final boolean add) {
    if (n == 0) {
      return constant;
    }
    final long point = x + shift;
    Z a = constant;
    Z b = Z.valueOf(point);
    for (int j = 1; j < n; ++j) {
      final Z c = b.multiply(point).signedAdd(add, a);
      a = b;
      b = c;
    }
    return b;
  }

  private void checkRows(final Family family, final long shift, final Z constant, final Z first, final boolean add) {
    final Sequence seq = new PolynomialDifferenceTriangle(0, family);
    assertEquals(first, seq.next());
    for (int n = 1; n <= 14; ++n) {
      final Z[] values = new Z[n + 1];
      for (int x = 0; x <= n; ++x) {
        values[x] = evaluate(n, x, shift, constant, add);
      }
      for (int k = 0; k <= n; ++k) {
        assertEquals(values[0], seq.next());
        for (int j = 0; j < n - k; ++j) {
          values[j] = values[j + 1].subtract(values[j]);
        }
      }
    }
  }

  public void testPolynomialDifferences() {
    checkRows(Family.FIBONACCI, 1, Z.ONE, Z.ONE, true);
    checkRows(Family.LUCAS, 1, Z.TWO, Z.ONE, true);
    checkRows(Family.PELL, 2, Z.ONE, Z.ONE, true);
    checkRows(Family.SHIFTED_LUCAS, 2, Z.TWO, Z.ONE, true);
    checkRows(Family.EVEN_LUCAS, 3, Z.TWO, Z.TWO, false);
  }
}

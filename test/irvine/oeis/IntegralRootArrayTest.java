package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a109.A109626;
import junit.framework.TestCase;

/**
 * Check every coefficient by direct truncated power multiplication.
 * @author Gregory Morse
 */
public class IntegralRootArrayTest extends TestCase {

  private Z coefficient(final Z[] root, final int exponent, final int degree) {
    Z[] power = new Z[degree + 1];
    power[0] = Z.ONE;
    for (int k = 1; k < power.length; ++k) {
      power[k] = Z.ZERO;
    }
    for (int factor = 0; factor < exponent; ++factor) {
      final Z[] next = new Z[degree + 1];
      for (int i = 0; i <= degree; ++i) {
        Z sum = Z.ZERO;
        for (int j = 0; j <= i && j < degree; ++j) {
          sum = sum.add(power[i - j].multiply(root[j]));
        }
        next[i] = sum;
      }
      power = next;
    }
    return power[degree];
  }

  public void testRows() {
    final A109626 actual = new A109626();
    for (int m = 1; m <= 10; ++m) {
      final Z[] root = new Z[20];
      root[0] = Z.ONE;
      assertEquals(Z.ONE, actual.matrixElement(m, 1));
      for (int k = 1; k < root.length; ++k) {
        final Z known = coefficient(root, m, k);
        long expected = 1;
        while (!known.subtract(expected).mod(Z.valueOf(m)).isZero()) {
          ++expected;
        }
        root[k] = Z.valueOf(expected).subtract(known).divide(m);
        assertEquals(Z.valueOf(expected), actual.matrixElement(m, k + 1));
      }
    }
  }
}

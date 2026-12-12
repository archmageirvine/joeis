package irvine.math.zi;

import irvine.math.z.Z;
import irvine.oeis.GaussianPrimePower;

import junit.framework.TestCase;

/**
 * Tests for Gaussian prime powers and arithmetic functions.
 * @author Gregory Morse
 */
public class GaussianFactorizationTest extends TestCase {

  public void testDerivative() {
    for (final Zi a : new Zi[] {new Zi(5, 0), new Zi(1, 2), new Zi(-2, 4), new Zi(0, -3)}) {
      for (final Zi b : new Zi[] {new Zi(2, 0), new Zi(-1, 2), new Zi(7, 7)}) {
        assertEquals(a.multiply(GaussianFactorization.derivative(b)).add(b.multiply(GaussianFactorization.derivative(a))),
          GaussianFactorization.derivative(a.multiply(b)));
      }
    }
    assertEquals(new Zi(2, -2), GaussianFactorization.derivative(Zi.TWO));
    assertEquals(new Zi(3, -3), GaussianFactorization.derivative(new Zi(5)));
  }

  public void testArithmetic() {
    final GaussianFactorization two = new GaussianFactorization(Zi.TWO);
    assertEquals(new Zi(1, 1), two.totient());
    assertEquals(new Zi(2, 3), two.divisorSum());
    assertEquals(new Zi(1, 2), two.unitaryDivisorSum());
  }

  public void testPrimePowers() {
    final GaussianPrimePower smaller = new GaussianPrimePower(13, false);
    final GaussianPrimePower larger = new GaussianPrimePower(13, true);
    for (long norm = 13; norm <= 28561; norm *= 13) {
      int count = 0;
      final long x = smaller.next().longValueExact();
      final long y = larger.next().longValueExact();
      for (long a = 1; 2 * a * a < norm; ++a) {
        for (long b = a + 1; a * a + b * b <= norm; ++b) {
          if (a * a + b * b == norm && Z.valueOf(a).gcd(Z.valueOf(b)).isOne()) {
            assertEquals(x, a);
            assertEquals(y, b);
            ++count;
          }
        }
      }
      assertEquals(1, count);
    }
  }
}

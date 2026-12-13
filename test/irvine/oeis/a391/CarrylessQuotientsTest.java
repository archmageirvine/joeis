package irvine.oeis.a391;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.CarrylessQuotients;
import junit.framework.TestCase;

/**
 * Check quotient variants, minimality and antidiagonal orientation.
 * @author Gregory Morse
 */
public class CarrylessQuotientsTest extends TestCase {

  public void testLeastNontrivialMultipliers() {
    final A391570 polynomial = new A391570();
    final A391572 ordinary = new A391572();
    for (long n = 1; n <= 200; ++n) {
      final Z value = Z.valueOf(n);
      final long p = polynomial.next().longValueExact();
      final long q = ordinary.next().longValueExact();
      for (long k = 3; k <= Math.max(p, q); k += 2) {
        final Z m = Z.valueOf(k);
        if (k <= p) {
          assertEquals(k == p, BinaryPolynomial.divideAndRemainder(value.multiply(k), m)[1].isZero());
        }
        if (k <= q) {
          assertEquals(k == q, BinaryPolynomial.multiply(value, m).mod(m).isZero());
        }
      }
    }
  }

  public void testAntidiagonalOrder() {
    final A391725 a = new A391725();
    final A391726 b = new A391726();
    final long[] expected = {1, 3, 1, 5, 3, 1};
    final long[] quotients = {1, 1, 2, 1, 2, 3};
    for (int k = 0; k < expected.length; ++k) {
      assertEquals(Z.valueOf(expected[k]), a.next());
      assertEquals(Z.valueOf(quotients[k]), b.next());
    }
  }

  public void testWideInput() {
    final Z n = Z.ONE.shiftLeft(67).add(5);
    for (final boolean division : new boolean[] {false, true}) {
      final Z k = CarrylessQuotients.term(n, 4, 2, division, false);
      final Z q = CarrylessQuotients.term(n, 4, 2, division, true);
      assertEquals(division ? k.multiply(n) : BinaryPolynomial.multiply(k, n),
        division ? BinaryPolynomial.multiply(k, q) : k.multiply(q));
    }
  }
}

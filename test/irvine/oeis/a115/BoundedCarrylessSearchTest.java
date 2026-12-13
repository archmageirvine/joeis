package irvine.oeis.a115;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.BoundedCarrylessSearch;
import irvine.oeis.a065.A065621;
import junit.framework.TestCase;

/**
 * Tests for the bounded search.
 * @author Gregory Morse
 */
public class BoundedCarrylessSearchTest extends TestCase {

  private Z brute(final Z a, final Z b, final int limit) {
    for (long i = 1; i <= limit; i += 2) {
      if (a.multiply(i).equals(BinaryPolynomial.multiply(b, Z.valueOf(i)))) {
        return Z.valueOf(i);
      }
    }
    return Z.ZERO;
  }

  public void testSearch() {
    for (long a = 1; a <= 25; ++a) {
      for (long b = 1; b <= 25; ++b) {
        for (final int limit : new int[] {0, 1, 5, 23, 127}) {
          final Z n = Z.valueOf(a);
          final Z m = Z.valueOf(b);
          assertEquals(a + "," + b + "," + limit, brute(n, m, limit),
            BoundedCarrylessSearch.leastOdd(n, m, Z.valueOf(limit)));
        }
      }
    }
  }

  public void testUpperBound() {
    final A065621 upper = new A065621();
    for (long n = 1; n <= 1024; ++n) {
      final Z a = Z.valueOf(n);
      final Z i = Z.ONE.shiftLeft(a.bitLength()).subtract(1);
      assertEquals(a.multiply(i), BinaryPolynomial.multiply(upper.a(a), i));
    }
  }
}

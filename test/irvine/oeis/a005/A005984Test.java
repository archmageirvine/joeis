package irvine.oeis.a005;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Sean A. Irvine
 */
public class A005984Test extends TestCase {

  // Compute the full polynomial for small masks, independently of the order recurrence.
  private Z g(final int n, final Z[] cache) {
    if (cache[n] == null) {
      Z lcm = Z.ONE;
      for (int k = 1; k <= n; k *= 2) {
        if ((n & k) != 0 && n != k) {
          final Z p = g(n - k, cache);
          lcm = BinaryPolynomial.multiply(lcm, BinaryPolynomial.divideAndRemainder(p, BinaryPolynomial.gcd(lcm, p))[0]);
        }
      }
      cache[n] = BinaryPolynomial.multiply(lcm, Z.valueOf(2L * n + 1));
    }
    return cache[n];
  }

  public void testG() {
    final Z[] vg = new Z[6];
    g(5, vg);
    assertNull(vg[0]);
    assertEquals(Z.THREE, vg[1]); // 1+x
    assertNull(vg[2]);
    assertNull(vg[3]);
    assertEquals(Z.valueOf(9), vg[4]); // 1+x^3
    assertEquals(Z.valueOf(83), vg[5]); // 1+x+x^4+x^6
  }

  public void testOrders() {
    final A005984 seq = new A005984();
    final Z[] cache = new Z[32];
    for (int n = 1; n < cache.length; n = 2 * n + 1) {
      Z p = g(n, cache);
      int order = 0;
      while (true) {
        final Z[] qr = BinaryPolynomial.divideAndRemainder(p, Z.THREE);
        if (!qr[1].isZero()) {
          break;
        }
        p = qr[0];
        ++order;
      }
      assertEquals(Z.valueOf(order), seq.next());
    }
  }
}

package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.prime.HomePrimeFactors;
import junit.framework.TestCase;

/**
 * Checks the grouping and multiplicities of the prime factors.
 * @author Gregory Morse
 */
public class HomePrimeFactorsTest extends TestCase {

  private void check(final int start) {
    final Sequence seq = new HomePrimeFactors(0, start);
    Z n = seq.next();
    assertEquals(Z.valueOf(start), n);
    while (true) {
      Z product = Z.ONE;
      Z previous = Z.ONE;
      final StringBuilder digits = new StringBuilder();
      while (product.compareTo(n) < 0) {
        final Z p = seq.next();
        assertTrue(p.compareTo(previous) >= 0);
        product = product.multiply(p);
        digits.append(p);
        previous = p;
      }
      assertEquals(n, product);
      if (previous.equals(n)) {
        assertNull(seq.next());
        return;
      }
      n = new Z(digits);
    }
  }

  public void testTrajectories() {
    check(4);
    check(16);
    check(44);
  }
}

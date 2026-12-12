package irvine.oeis.a391;

import irvine.factor.factor.Jaguar;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a065.A065621;
import junit.framework.TestCase;

/**
 * Check completeness and ordering against a direct odd-composite scan.
 * @author Gregory Morse
 */
public class CarrylessDivisorProductTest extends TestCase {

  private void check(final Sequence seq, final int minFactors) {
    final A065621 p = new A065621();
    Z term = seq.next();
    for (int n = 3; n < 80000; n += 2) {
      if (Jaguar.factor(n).bigOmega() < minFactors) {
        continue;
      }
      boolean good = true;
      for (int d = 3; d * d <= n; d += 2) {
        if (n % d == 0 && !Z.valueOf(n).equals(BinaryPolynomial.multiply(p.a(d), Z.valueOf(n / d)))) {
          good = false;
          break;
        }
      }
      if (good) {
        assertEquals(Z.valueOf(n), term);
        term = seq.next();
      }
    }
    assertTrue(term.compareTo(Z.valueOf(80000)) > 0);
  }

  public void testCompleteness() {
    check(new A391248(), 2);
    check(new A391252(), 3);
  }
}

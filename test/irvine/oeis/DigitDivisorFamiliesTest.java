package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a346.A346950;
import irvine.oeis.a346.A346951;
import irvine.oeis.a346.A346953;
import irvine.oeis.a346.A346956;
import junit.framework.TestCase;

/**
 * Tests of the divisor product and decimal divisor formulas.
 * @author Gregory Morse
 */
public class DigitDivisorFamiliesTest extends TestCase {

  public void testTerminalDigits() {
    final Sequence product = new A346950();
    final Sequence index = new A346951();
    final Sequence count = new A346953();
    for (int n = 9; n <= 2000; n += 10) {
      long k = 0;
      for (int x = 3; x <= n; x += 10) {
        if (n % x == 0 && n / x % 10 == 3) {
          ++k;
        }
      }
      if (k > 0) {
        assertEquals(Z.valueOf(n), product.next());
        assertEquals(Z.valueOf((n - 9) / 10), index.next());
        assertEquals(Z.valueOf(k), count.next());
      }
    }
  }

  public void testProductResidue() {
    final Sequence seq = new A346956();
    for (int n = 1; n <= 512; ++n) {
      long sum = 0;
      Z product = Z.ONE;
      for (int d = 1; d <= n; ++d) {
        if (n % d == 0) {
          sum += d;
          product = product.multiply(d);
        }
      }
      final long r = product.mod(sum);
      if (r != 0 && sum % r == 0 && product.mod(r) == 0) {
        assertEquals(Z.valueOf(n), seq.next());
      }
    }
  }
}

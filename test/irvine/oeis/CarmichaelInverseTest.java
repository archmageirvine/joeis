package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.group.ReducedTotientInverse;
import irvine.math.z.Z;
import irvine.oeis.a200.A200982;
import junit.framework.TestCase;

/**
 * Check reduced-totient inverses and power sums against direct enumeration.
 * @author Gregory Morse
 */
public class CarmichaelInverseTest extends TestCase {

  public void testInverse() {
    // Every local prime-power factor with exponent dividing 1 <= n <= 10
    // has prime at most 11, and the product of the allowed prime powers is at most 504.
    final int[] count = new int[11];
    final int[] largest = new int[11];
    for (int m = 1; m <= 512; ++m) {
      final int exponent = Functions.CARMICHAEL_LAMBDA.i(m);
      if (exponent < count.length) {
        ++count[exponent];
        largest[exponent] = m;
      }
    }
    for (int n = 1; n < count.length; ++n) {
      assertEquals(Z.valueOf(count[n]), ReducedTotientInverse.count(Z.valueOf(n)));
      assertEquals(Z.valueOf(largest[n]), ReducedTotientInverse.largest(Z.valueOf(n)));
    }
  }

  public void testPowerSums() {
    final Sequence seq = new A200982();
    assertEquals(Z.ONE, seq.next());
    Z next = seq.next();
    for (int n = 3; n <= 200; ++n) {
      final Z modulus = Z.valueOf(n);
      final Z exponent = Functions.CARMICHAEL_LAMBDA.z(n).divide2();
      Z sum = Z.ZERO;
      for (int j = 1; j < n; ++j) {
        sum = sum.add(Z.valueOf(j).modPow(exponent, modulus));
      }
      if (sum.mod(modulus).isZero()) {
        assertEquals(modulus, next);
        next = seq.next();
      }
    }
    assertTrue(next.compareTo(Z.valueOf(200)) > 0);
  }
}

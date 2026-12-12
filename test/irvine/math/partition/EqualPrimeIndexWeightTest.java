package irvine.math.partition;

import irvine.math.z.Z;
import irvine.oeis.a056.A056239;
import junit.framework.TestCase;

/**
 * Compare the divisor dynamic program with explicit multiplicative partitions.
 * @author Gregory Morse
 */
public class EqualPrimeIndexWeightTest extends TestCase {

  private final A056239 mWeight = new A056239();

  private void enumerate(final long n, final long least, final long required, final int length, final long[] result) {
    if (n == 1) {
      ++result[0];
      result[1] = Math.max(result[1], length);
      return;
    }
    for (long d = least; d <= n; ++d) {
      if (n % d == 0) {
        final long w = mWeight.a(d).longValueExact();
        if (required == 0 || w == required) {
          enumerate(n / d, d, w, length + 1, result);
        }
      }
    }
  }

  public void testExplicitFactorizations() {
    for (long n = 1; n <= 120; ++n) {
      final long[] result = {0, 0};
      enumerate(n, 2, 0, 0, result);
      assertEquals(Z.valueOf(result[0]), EqualPrimeIndexWeight.count(Z.valueOf(n)));
      assertEquals(Z.valueOf(result[1]), EqualPrimeIndexWeight.maxLength(Z.valueOf(n)));
      long balanced = 0;
      for (long d = 1; d <= n; ++d) {
        if (n % d == 0 && mWeight.a(d).equals(mWeight.a(n / d))) {
          ++balanced;
        }
      }
      assertEquals(Z.valueOf(balanced), EqualPrimeIndexWeight.balancedDivisors(Z.valueOf(n)));
    }
  }

  public void testNested() {
    assertTrue(EqualPrimeIndexWeight.nested(Z.ONE, true));
    assertTrue(EqualPrimeIndexWeight.nested(Z.valueOf(35), false));
    assertFalse(EqualPrimeIndexWeight.nested(Z.valueOf(35), true));
    assertTrue(EqualPrimeIndexWeight.nested(Z.valueOf(667), true));
  }
}

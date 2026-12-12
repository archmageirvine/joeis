package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Independent small enumerations of restricted multiplicative partitions.
 * @author Gregory Morse
 */
public class RestrictedFactorizationSequenceTest extends TestCase {

  private long multiplicities(final int n, final int divisor, final boolean distinct, final int parity) {
    if (n == 1) {
      return parity == 0 ? 1 : 0;
    }
    if (divisor > n) {
      return 0;
    }
    long count = multiplicities(n, divisor + 2, distinct, parity);
    int rest = n;
    int used = 0;
    while (rest % divisor == 0 && (!distinct || used == 0)) {
      rest /= divisor;
      count += multiplicities(rest, divisor + 2, distinct, parity ^ (++used & 1));
    }
    return count;
  }

  public void testEvenFactorCounts() {
    final RestrictedFactorizationSequence counted = new RestrictedFactorizationSequence(Z::isEven, false, k -> (k & 1) == 0);
    final RestrictedFactorizationSequence distinct = new RestrictedFactorizationSequence(Z::isEven, true, k -> (k & 1) != 0);
    for (int n = 1; n <= 200; ++n) {
      assertEquals(Z.valueOf(multiplicities(n, 2, false, 0)), counted.next());
      assertEquals(Z.valueOf(multiplicities(n, 2, true, 1)), distinct.next());
    }
  }
}

package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test multiset counts directly, without binary carries.
 * @author Gregory Morse
 */
public class SignedPowerMultisetsTest extends TestCase {

  private long count(final int min, final int max, final int length, final int sum) {
    if (length == 0) {
      return sum == 0 ? 1 : 0;
    }
    long total = 0;
    for (int x = min; x <= max; ++x) {
      total += count(x, max, length - 1, sum + (x < 0 ? -(1 << -x) : 1 << x));
    }
    return total;
  }

  public void testSmall() {
    final SignedPowerMultisets seq = new SignedPowerMultisets();
    for (int n = 1; n <= 6; ++n) {
      for (int k = 1; k <= 3; ++k) {
        final int max = n + k - 2;
        assertEquals(Z.valueOf(count(-max, max, n, 0)), seq.matrixElement(n, k));
      }
    }
  }
}

package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.prime.TruncatablePrimes;
import irvine.oeis.prime.TruncatablePrimes.Output;
import junit.framework.TestCase;

/**
 * Checks the prime trees against direct truncation in small bases.
 * @author Gregory Morse
 */
public class TruncatablePrimesTest extends TestCase {

  private boolean valid(final int n, final int base, final boolean left) {
    final String s = Integer.toString(n, base);
    for (int k = 0; k < s.length(); ++k) {
      final String t = left ? s.substring(k) : s.substring(0, s.length() - k);
      if (t.charAt(0) == '0' || !new Z(t, base).isPrime()) {
        return false;
      }
    }
    return true;
  }

  public void testTruncation() {
    for (int b = 3; b <= 5; ++b) {
      for (final boolean left : new boolean[] {false, true}) {
        final Sequence seq = new TruncatablePrimes(b, left, Output.VALUES);
        for (int n = 2; n < 2500; ++n) {
          if (valid(n, b, left)) {
            assertEquals(Z.valueOf(n), seq.next());
          }
        }
        if (!left) {
          assertNull(seq.next());
        }
      }
    }
  }
}

package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Checks digit-tree enumeration against direct division and gcd tests.
 * @author Gregory Morse
 */
public class DigitTruncationCoprimalityTest extends TestCase {

  private static int gcd(int a, int b) {
    while (b != 0) {
      final int r = a % b;
      a = b;
      b = r;
    }
    return a;
  }

  private static boolean accepts(final int base, final int k, final boolean coprime) {
    for (int n = k; n > 0; n /= base) {
      if ((gcd(n, n / base) == 1) != coprime) {
        return false;
      }
    }
    return true;
  }

  public void testInitialRanges() {
    for (int base = 2; base <= 16; ++base) {
      for (final boolean coprime : new boolean[] {false, true}) {
        final Sequence seq = new DigitTruncationCoprimality(base, coprime);
        for (int n = 1; n <= 2000; ++n) {
          if (accepts(base, n, coprime)) {
            assertEquals("base=" + base + ", coprime=" + coprime, Z.valueOf(n), seq.next());
          }
        }
      }
    }
  }

  public void testEmptyTree() {
    assertNull(new DigitTruncationCoprimality(2, false).next());
  }
}

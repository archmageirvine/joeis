package irvine.oeis;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test completeness of the substring search including the finite length bound.
 * @author Gregory Morse
 */
public class NonprimeSubstringsTest extends TestCase {

  private final Fast mPrime = new Fast();

  private void check(final String s, final int count) {
    if (s.length() == 9) {
      assertTrue(count >= 13);
    } else {
      assertTrue(count >= s.length() - 3);
      if (count < 13) {
        for (char d = '0'; d <= '9'; ++d) {
          final String t = s + d;
          int c = count;
          for (int i = 0; i < t.length(); ++i) {
            if (t.charAt(i) == '0' || !mPrime.isPrime(Long.parseLong(t.substring(i)))) {
              ++c;
            }
          }
          check(t, c);
        }
      }
    }
  }

  public void testBounds() {
    check("", 0);
  }

  public void testOne() {
    final Sequence seq = new NonprimeSubstrings(1);
    assertEquals(Z.ONE, seq.next());
    seq.skip(49);
    assertEquals(Z.valueOf(3797), seq.next());
    assertNull(seq.next());
  }
}

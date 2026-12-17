package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test the digit search by scanning unused integers directly.
 * @author Gregory Morse
 */
public class GreedyDigitTriplesTest extends TestCase {

  private boolean valid(final String s) {
    for (int i = 2; i < s.length(); ++i) {
      if (s.charAt(i - 2) < s.charAt(i - 1) && s.charAt(i - 1) < s.charAt(i)) {
        return false;
      }
    }
    return true;
  }

  public void testIncreasing() {
    final Sequence seq = new GreedyDigitTriples((d, e) -> d < e, (e, f) -> e < f);
    final Set<Integer> used = new HashSet<>();
    String suffix = "";
    for (int i = 0; i < 300; ++i) {
      int n = 1;
      while (used.contains(n) || !valid(suffix + n)) {
        ++n;
      }
      assertEquals(Z.valueOf(n), seq.next());
      used.add(n);
      suffix += n;
      suffix = suffix.substring(Math.max(0, suffix.length() - 2));
    }
  }

  public void testForcedNines() {
    final Sequence seq = new GreedyDigitTriples((d, e) -> d <= e, (e, f) -> e > f);
    seq.skip(8);
    for (int k = 1; k <= 25; ++k) {
      assertEquals(Z.TEN.pow(k).subtract(1), seq.next());
    }
  }
}

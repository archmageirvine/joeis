package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the first-maximum recurrence with literal pattern avoidance.
 * @author Gregory Morse
 */
public class InversionSequenceFirstMaximumTest extends TestCase {

  private boolean forbidden(final int a, final int b, final int c, final InversionSequenceFirstMaximum.Mode mode) {
    if (c < a && a < b) {
      return true;
    }
    switch (mode) {
      case P011:
        return a < b && b == c;
      case P100:
        return a > b && b == c;
      case P201:
        return b < c && c < a;
      case P110:
        return a == b && b > c;
      default:
        return false;
    }
  }

  private long count(final int[] word, final int n, final InversionSequenceFirstMaximum.Mode mode) {
    if (n == word.length) {
      return 1;
    }
    long count = 0;
    for (int c = 0; c <= n; ++c) {
      boolean ok = true;
      for (int i = 0; i < n && ok; ++i) {
        for (int j = i + 1; j < n && ok; ++j) {
          ok = !forbidden(word[i], word[j], c, mode);
        }
      }
      if (ok) {
        word[n] = c;
        count += count(word, n + 1, mode);
      }
    }
    return count;
  }

  public void testFirstMaximum() {
    for (final InversionSequenceFirstMaximum.Mode mode : InversionSequenceFirstMaximum.Mode.values()) {
      final Sequence seq = new InversionSequenceFirstMaximum(mode);
      for (int n = 0; n <= 8; ++n) {
        assertEquals(mode + " n=" + n, Z.valueOf(count(new int[n], 0, mode)), seq.next());
      }
    }
  }
}

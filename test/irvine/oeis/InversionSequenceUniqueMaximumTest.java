package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.InversionSequenceUniqueMaximum.Pattern;
import junit.framework.TestCase;

/**
 * Check the unique-maximum recurrences against direct pattern avoidance.
 * @author Gregory Morse
 */
public class InversionSequenceUniqueMaximumTest extends TestCase {

  private static boolean forbidden(final Pattern p, final int a, final int b, final int c) {
    final boolean lowRepeat = a > b && b == c;
    final boolean highRepeat = a == b && b > c;
    final boolean endsRepeat = a == c && a > b;
    final boolean descent201 = a > c && c > b;
    switch (p) {
      case P000_201:
        return a == b && b == c || descent201;
      case P100_110:
        return lowRepeat || highRepeat;
      case P100_101:
        return lowRepeat || endsRepeat;
      case P110_201:
        return highRepeat || descent201;
      default:
        return endsRepeat || a > b && b > c;
    }
  }

  private long count(final Pattern p, final int[] prefix, final int n) {
    if (n == prefix.length) {
      return 1;
    }
    long count = 0;
    for (int c = 0; c <= n; ++c) {
      boolean ok = true;
      for (int j = 1; j < n && ok; ++j) {
        for (int i = 0; i < j && ok; ++i) {
          ok = !forbidden(p, prefix[i], prefix[j], c);
        }
      }
      if (ok) {
        prefix[n] = c;
        count += count(p, prefix, n + 1);
      }
    }
    return count;
  }

  public void testLiteralTriples() {
    for (final Pattern p : Pattern.values()) {
      final Sequence seq = new InversionSequenceUniqueMaximum(p);
      for (int n = 0; n <= 8; ++n) {
        assertEquals(p + " n=" + n, Z.valueOf(count(p, new int[n], 0)), seq.next());
      }
    }
  }
}

package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a336.A336071;
import junit.framework.TestCase;

/**
 * Check the packed suffix counts for the two equivalent vincular patterns.
 * @author Gregory Morse
 */
public class InversionSeenValuesTest extends TestCase {

  private long count(final int[] prefix, final int n, final boolean ascent) {
    if (n == prefix.length) {
      return 1;
    }
    long count = 0;
    for (int c = 0; c <= n; ++c) {
      boolean ok = true;
      for (int i = 0; i + 1 < n && ok; ++i) {
        ok = ascent ? prefix[i] != c || prefix[n - 1] >= c
          : prefix[i] != prefix[n - 1] || prefix[n - 1] <= c;
      }
      if (ok) {
        prefix[n] = c;
        count += count(prefix, n + 1, ascent);
      }
    }
    return count;
  }

  public void testVincularOccurrences() {
    final Sequence seq = new A336071();
    for (int n = 1; n <= 8; ++n) {
      final Z value = seq.next();
      assertEquals("1-01 n=" + n, Z.valueOf(count(new int[n], 0, true)), value);
      assertEquals("1-10 n=" + n, Z.valueOf(count(new int[n], 0, false)), value);
    }
  }
}

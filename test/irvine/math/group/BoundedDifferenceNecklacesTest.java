package irvine.math.group;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Count small orbits by their least rotated word rather than by fixed points.
 * @author Gregory Morse
 */
public class BoundedDifferenceNecklacesTest extends TestCase {

  private static boolean minimum(final int[] word, final int radix, final int code, final boolean reversal) {
    for (int shift = 0; shift < word.length; ++shift) {
      for (int dir = reversal ? -1 : 1; dir <= 1; dir += 2) {
        int ordinal = 0;
        for (int i = word.length - 1; i >= 0; --i) {
          ordinal = ordinal * radix + word[(shift + dir * i + word.length) % word.length];
        }
        if (ordinal < code) {
          return false;
        }
      }
    }
    return true;
  }

  private static int count(final int n, final int k, final boolean reversal) {
    final int radix = 2 * k + 1;
    int total = 0;
    for (int code = 0; code < Math.pow(radix, n); ++code) {
      final int[] word = new int[n];
      int x = code;
      int sum = 0;
      for (int i = 0; i < n; ++i) {
        word[i] = x % radix;
        sum += word[i] - k;
        x /= radix;
      }
      boolean ok = sum == 0;
      for (int i = 0; ok && i < n; ++i) {
        ok = Math.abs(word[i] - word[(i + 1) % n]) <= k;
      }
      if (ok && minimum(word, radix, code, reversal)) {
        ++total;
      }
    }
    return total;
  }

  public void testBoundedDifferences() {
    for (int k = 1; k <= 3; ++k) {
      final BoundedDifferenceNecklaces necklaces = new BoundedDifferenceNecklaces(k, false);
      final BoundedDifferenceNecklaces bracelets = new BoundedDifferenceNecklaces(k, true);
      for (int n = 1; n <= 6; ++n) {
        assertEquals(Z.valueOf(count(n, k, false)), necklaces.count(n));
        assertEquals(Z.valueOf(count(n, k, true)), bracelets.count(n));
      }
    }
  }
}

package irvine.math.group;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Independently enumerate the least indexed words in small constrained orbits.
 * @author Gregory Morse
 */
public class EnergyNecklacesTest extends TestCase {

  private static int transform(final int[] word, final int radix, final int shift, final int dir) {
    int code = 0;
    for (int i = word.length - 1; i >= 0; --i) {
      code = code * radix + word[(shift + dir * i + word.length) % word.length];
    }
    return code;
  }

  private static int count(final int n, final int k, final boolean reversal) {
    final int radix = 2 * k + 1;
    int result = 0;
    for (int code = 0; code < Math.pow(radix, n); ++code) {
      final int[] word = new int[n];
      int x = code;
      int sum = 0;
      int squares = 0;
      for (int j = 0; j < n; ++j) {
        word[j] = x % radix;
        x /= radix;
        final int v = word[j] - k;
        sum += v;
        squares += v * v;
      }
      if (sum == 0 && 3 * squares <= n * k * (k + 1)) {
        boolean least = true;
        for (int d = 0; d < n; ++d) {
          least &= code <= transform(word, radix, d, 1);
          if (reversal) {
            least &= code <= transform(word, radix, d, -1);
          }
        }
        if (least) {
          ++result;
        }
      }
    }
    return result;
  }

  public void testMomentBound() {
    for (int k = 1; k <= 3; ++k) {
      for (int mode = 0; mode < 2; ++mode) {
        final boolean reversal = mode != 0;
        final EnergyNecklaces necklaces = new EnergyNecklaces(k, reversal);
        for (int n = 1; n <= 6; ++n) {
          assertEquals(Z.valueOf(count(n, k, reversal)), necklaces.count(n));
          if (n == k) {
            assertEquals(necklaces.count(n), EnergyNecklaces.diagonal(n, reversal));
          }
        }
      }
    }
    for (int n = 1; n <= 8; ++n) {
      for (int mode = 0; mode < 2; ++mode) {
        final boolean reversal = mode != 0;
        assertEquals(new EnergyNecklaces(n, reversal).count(n), EnergyNecklaces.diagonal(n, reversal));
      }
    }
  }
}

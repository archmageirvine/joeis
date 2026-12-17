package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test overlapping mean windows against all ternary words.
 * @author Gregory Morse
 */
public class OverlappingMeanWindowsTest extends TestCase {

  private boolean matches(final int[] a, final int start, final int w, final int size) {
    int sum = 0;
    for (int i = 0; i < w; ++i) {
      sum += a[start + i];
    }
    for (int mask = 1; mask < 1 << w; ++mask) {
      if (Integer.bitCount(mask) == size) {
        int sub = 0;
        for (int i = 0; i < w; ++i) {
          if ((mask & (1 << i)) != 0) {
            sub += a[start + i];
          }
        }
        if (w * sub == size * sum) {
          return true;
        }
      }
    }
    return false;
  }

  public void testSmall() {
    for (int w = 3; w <= 7; ++w) {
      for (int size = 1; 2 * size <= w; ++size) {
        final int[] a = new int[w + 1];
        final int[] counts = new int[3];
        for (int j = 0; j < (int) Math.pow(3, a.length); ++j) {
          int t = j;
          for (int i = 0; i < a.length; ++i) {
            a[i] = t % 3;
            t /= 3;
          }
          ++counts[(matches(a, 0, w, size) ? 1 : 0) + (matches(a, 1, w, size) ? 1 : 0)];
        }
        for (final boolean avoid : new boolean[] {false, true}) {
          final Sequence seq = new OverlappingMeanWindows(w, size, avoid);
          seq.next();
          assertEquals(Z.valueOf(counts[avoid ? 0 : 2]), seq.next());
        }
      }
    }
  }
}

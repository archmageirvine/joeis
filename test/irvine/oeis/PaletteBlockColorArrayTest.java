package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Checks the palette rule by enumerating complete arrays and canonical labels.
 * @author Gregory Morse
 */
public class PaletteBlockColorArrayTest extends TestCase {

  private static int colors(final int[] a, final int w, final int p) {
    return (1 << a[p]) | (1 << a[p + 1]) | (1 << a[p + w]) | (1 << a[p + w + 1]);
  }

  private static boolean valid(final int[] a, final int h, final int w) {
    for (int i = 0; i + 1 < h; ++i) {
      for (int j = 0; j + 1 < w; ++j) {
        final int p = i * w + j;
        final int set = colors(a, w, p);
        if ((j > 0 && set == colors(a, w, p - 1)) || (i > 0 && set == colors(a, w, p - w))) {
          return false;
        }
      }
    }
    return true;
  }

  private static long brute(final int[] a, final int h, final int w, final int q, final boolean canonical, final int pos, final int seen) {
    if (pos == a.length) {
      return valid(a, h, w) ? 1 : 0;
    }
    long count = 0;
    final int limit = canonical ? Math.min(seen + 1, q) : q;
    for (int k = 0; k < limit; ++k) {
      a[pos] = k;
      count += brute(a, h, w, q, canonical, pos + 1, Math.max(k + 1, seen));
    }
    return count;
  }

  public void testColorSets() {
    for (final boolean canonical : new boolean[] {false, true}) {
      for (int q = 2; q <= 4; ++q) {
        final PaletteBlockColorArray a = new PaletteBlockColorArray(q, canonical);
        for (int h = 2; h <= 3; ++h) {
          for (int w = 2; w <= 3; ++w) {
            assertEquals(Z.valueOf(brute(new int[h * w], h, w, q, canonical, 0, 0)), a.matrixElement(h - 1, w - 1));
          }
        }
      }
    }
  }
}

package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import junit.framework.TestCase;

/**
 * Test consecutive neighbor requirements by exhaustive coloring.
 * @author Gregory Morse
 */
public class ConsecutiveNeighborStripTest extends TestCase {

  private boolean valid(final int[] a, final int w, final int max, final Directions dir, final boolean proper) {
    for (int i = 0; i < a.length; ++i) {
      boolean lower = a[i] == 0;
      boolean higher = a[i] == max;
      for (int j = 0; j < a.length; ++j) {
        final int y = j / w - i / w;
        final int x = j % w - i % w;
        if (i != j && Math.abs(y) <= 1 && Math.abs(x) <= 1 && dir.includes(y, x)) {
          if (proper && a[i] == a[j]) {
            return false;
          }
          lower |= a[i] - 1 == a[j];
          higher |= a[i] + 1 == a[j];
        }
      }
      if (!lower || !higher) {
        return false;
      }
    }
    return true;
  }

  public void testSmall() {
    for (final Directions dir : Directions.values()) {
      for (final boolean proper : new boolean[] {false, true}) {
        for (int max = 2; max <= 3; ++max) {
          for (int w = 2; w <= 3; ++w) {
            final Sequence seq = new ConsecutiveNeighborStrip(w, max, dir, proper);
            for (int h = 2; h * w <= 6; ++h) {
              final int[] a = new int[w * h];
              int count = 0;
              for (int t = Z.valueOf(max + 1).pow(a.length).intValueExact() - 1; t >= 0; --t) {
                int v = t;
                for (int i = 0; i < a.length; ++i) {
                  a[i] = v % (max + 1);
                  v /= max + 1;
                }
                if (valid(a, w, max, dir, proper)) {
                  ++count;
                }
              }
              assertEquals(Z.valueOf(count), seq.next());
            }
          }
        }
      }
    }
  }
}

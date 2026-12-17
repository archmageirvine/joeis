package irvine.oeis.array;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import junit.framework.TestCase;

/**
 * Compare against all small input arrays.
 * @author Gregory Morse
 */
public class NeighborhoodMinimaTest extends TestCase {

  private int direct(final int n, final int k, final int q, final int flags) {
    final Set<String> seen = new HashSet<>();
    final int[] a = new int[n * k];
    do {
      final int[] b = a.clone();
      for (int i = 0; i < a.length; ++i) {
        for (int j = 0; j < a.length; ++j) {
          final int dr = j / k - i / k;
          final int dc = j % k - i % k;
          final int flag = dr == 0 ? 1 : dc == 0 ? 2 : dr == dc ? 4 : 8;
          if (Math.abs(dc) <= 1 && Math.abs(dr) <= 1 && (flags & flag) != 0) {
            b[i] = Math.min(b[i], a[j]);
          }
        }
      }
      seen.add(Arrays.toString(b));
      int pos = 0;
      while (pos < a.length && ++a[pos] == q) {
        a[pos++] = 0;
      }
      if (pos == a.length) {
        return seen.size();
      }
    } while (true);
  }

  public void testSmall() {
    for (final int flags : new int[] {3, 9, 11, 13, 15}) {
      for (int q = 2; q <= 4; ++q) {
        final NeighborhoodMinima seq = new NeighborhoodMinima(q - 1, (flags & 2) != 0, (flags & 4) != 0, (flags & 8) != 0);
        for (int n = 1; n <= 4; ++n) {
          for (int k = 1; n * k <= 6; ++k) {
            assertEquals(direct(n, k, q, flags), seq.matrixElement(n, k).intValueExact());
          }
        }
      }
    }
  }
}

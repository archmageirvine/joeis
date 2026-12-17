package irvine.oeis.array;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import junit.framework.TestCase;

/**
 * Direct move enumeration on small boards.
 * @author Gregory Morse
 */
public class SwapFreeOccupanciesTest extends TestCase {

  private void visit(final Set<String> seen, final int[] a, final int[] moves, final int k, final int i, final int flags, final int limit) {
    if (i == a.length) {
      seen.add(Arrays.toString(a));
      return;
    }
    for (int j = 0; j < a.length; ++j) {
      final int dr = j / k - i / k;
      final int dc = j % k - i % k;
      final int flag = dr == 0 ? 1 : dc == 0 ? 2 : dr == dc ? 4 : 8;
      if (j != i && Math.abs(dc) <= 1 && Math.abs(dr) <= 1 && (flags & flag) != 0 && (j > i || moves[j] != i) && a[j] < limit) {
        moves[i] = j;
        ++a[j];
        visit(seen, a, moves, k, i + 1, flags, limit);
        --a[j];
      }
    }
  }

  public void testSmall() {
    for (final int flags : new int[] {3, 9, 11, 13, 15}) {
      for (final int limit : new int[] {2, 8}) {
        final SwapFreeOccupancies seq = new SwapFreeOccupancies((flags & 2) != 0, (flags & 4) != 0, (flags & 8) != 0, limit);
        for (int n = 1; n <= 4; ++n) {
          for (int k = 1; n * k <= 8; ++k) {
            final Set<String> seen = new HashSet<>();
            visit(seen, new int[n * k], new int[n * k], k, 0, flags, limit);
            assertEquals(seen.size(), seq.matrixElement(n, k).intValueExact());
          }
        }
      }
    }
  }
}

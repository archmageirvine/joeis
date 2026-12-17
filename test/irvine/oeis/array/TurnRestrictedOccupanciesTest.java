package irvine.oeis.array;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import junit.framework.TestCase;

/**
 * Direct move enumeration on small boards.
 * @author Gregory Morse
 */
public class TurnRestrictedOccupanciesTest extends TestCase {

  private void visit(final Set<String> seen, final int[] a, final int[] moves, final int k, final int i, final int flags, final int mode) {
    if (i == a.length) {
      for (int u = 0; u < a.length; ++u) {
        final int v = moves[u];
        final int w = moves[v];
        if (u != v && v != w) {
          final int x = v % k - u % k;
          final int y = v / k - u / k;
          final int dx = w % k - v % k;
          final int dy = w / k - v / k;
          if (((mode & 2) == 0 && x == dx && y == dy) || ((mode & 4) == 0 && x * dy < y * dx) || ((mode & 8) == 0 && u == w)) {
            return;
          }
        }
      }
      seen.add(Arrays.toString(a));
      return;
    }
    for (int j = 0; j < a.length; ++j) {
      final int dr = j / k - i / k;
      final int dc = j % k - i % k;
      final int flag = dr == 0 ? 1 : dc == 0 ? 2 : dr == dc ? 4 : 8;
      if ((j != i || (mode & 1) != 0) && Math.abs(dc) <= 1 && Math.abs(dr) <= 1 && (flags & flag) != 0) {
        moves[i] = j;
        ++a[j];
        visit(seen, a, moves, k, i + 1, flags, mode);
        --a[j];
      }
    }
  }

  public void testSmall() {
    for (final int flags : new int[] {3, 9, 11, 13, 15}) {
      for (final int mode : new int[] {2, 8, 9, 10, 11, 12, 13}) {
        final TurnRestrictedOccupancies seq = new TurnRestrictedOccupancies((flags & 2) != 0, (flags & 4) != 0, (flags & 8) != 0, (mode & 1) != 0, (mode & 2) != 0, (mode & 4) != 0, (mode & 8) != 0);
        for (int n = 1; n <= 4; ++n) {
          for (int k = 1; n * k <= 6; ++k) {
            final Set<String> seen = new HashSet<>();
            visit(seen, new int[n * k], new int[n * k], k, 0, flags, mode);
            assertEquals(seen.size(), seq.matrixElement(n, k).intValueExact());
          }
        }
      }
    }
  }
}

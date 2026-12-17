package irvine.oeis.a342;

import irvine.oeis.FiniteSequence;

/**
 * A342151 Maximum number of safe (i.e., not attacked) squares when placing n queens on a standard 8 X 8 chessboard.
 * @author Georg Fischer
 */
public class A342151 extends FiniteSequence {

  private static void search(final int[] best, final long[] safe, final int queens, final int start, final long free) {
    final int count = Long.bitCount(free);
    best[queens] = Math.max(best[queens], count);
    // Queen attacks are symmetric: the free squares can exchange roles with the queens.
    best[count] = Math.max(best[count], queens);
    if (count > queens) {
      for (int k = start; k < safe.length; ++k) {
        final long next = free & safe[k];
        if (Long.bitCount(next) > queens) {
          search(best, safe, queens + 1, k + 1, next);
        }
      }
    }
  }

  private static int[] counts() {
    final long[] safe = new long[64];
    for (int i = 0; i < 64; ++i) {
      for (int j = 0; j < 64; ++j) {
        final int dx = Math.abs(i % 8 - j % 8);
        final int dy = Math.abs(i / 8 - j / 8);
        if (dx != 0 && dy != 0 && dx != dy) {
          safe[i] |= 1L << j;
        }
      }
    }
    final int[] best = new int[65];
    search(best, safe, 0, 0, -1L);
    for (int i = 63; i >= 0; --i) {
      best[i] = Math.max(best[i], best[i + 1]);
    }
    return best;
  }

  /** Construct the sequence. */
  public A342151() {
    super(0, FINITE, counts());
  }
}

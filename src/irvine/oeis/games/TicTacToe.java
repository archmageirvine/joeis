package irvine.oeis.games;

import java.util.HashSet;
import java.util.Set;

import irvine.oeis.FiniteSequence;

/**
 * Legal games and positions in three-by-three tic-tac-toe.
 * @author Gregory Morse
 */
public class TicTacToe extends FiniteSequence {

  /** Count histories, boards, or symmetry classes satisfying a condition. */
  protected enum Count { WINS, BOARDS, CLASSES, TERMINAL, X_WINS, O_WINS }

  private static boolean won(final int bits) {
    for (final int line : LINES) {
      if ((bits & line) == line) {
        return true;
      }
    }
    return false;
  }

  private static final int[] LINES = {7, 7 << 3, 7 << 6, 73, 73 << 1, 73 << 2, 273, 84};

  private static int transform(final int bits, final boolean reflect) {
    int result = 0;
    for (int i = 0; i < 9; ++i) {
      if ((bits & (1 << i)) != 0) {
        final int r = i / 3;
        final int c = i % 3;
        result |= 1 << (3 * c + (reflect ? r : 2 - r));
      }
    }
    return result;
  }

  private static int canonical(int x, int o) {
    int min = Integer.MAX_VALUE;
    for (int k = 0; k < 4; ++k) {
      min = Math.min(min, (x << 9) | o);
      min = Math.min(min, (transform(x, true) << 9) | transform(o, true));
      x = transform(x, false);
      o = transform(o, false);
    }
    return min;
  }

  private static final class Search {
    private final int[][] mCounts = new int[Count.values().length][10];
    private final Set<Integer> mBoards = new HashSet<>();
    private final Set<Integer> mClasses = new HashSet<>();

    // Score from X's perspective. Visit all histories, even after finding a winning move.
    private int play(final int x, final int o, final int n) {
      final boolean cross = (n & 1) == 0;
      final boolean win = won(cross ? o : x);
      int score = 0;
      if (win) {
        ++mCounts[Count.WINS.ordinal()][n - 1];
        score = cross ? -1 : 1;
      } else if (n < 9) {
        score = cross ? -1 : 1;
        for (int free = 511 ^ (x | o); free != 0; free &= free - 1) {
          final int bit = Integer.lowestOneBit(free);
          score = cross ? Math.max(score, play(x | bit, o, n + 1)) : Math.min(score, play(x, o | bit, n + 1));
        }
      }
      if (mBoards.add((x << 9) | o)) {
        ++mCounts[Count.BOARDS.ordinal()][n];
        if (mClasses.add(canonical(x, o))) {
          ++mCounts[Count.CLASSES.ordinal()][n];
          if (win || n == 9) {
            ++mCounts[Count.TERMINAL.ordinal()][n];
          }
          if (score != 0) {
            ++mCounts[(score > 0 ? Count.X_WINS : Count.O_WINS).ordinal()][n];
          }
        }
      }
      return score;
    }
  }

  private static int[][] counts() {
    final Search search = new Search();
    search.mCounts[Count.WINS.ordinal()] = new int[9];
    search.play(0, 0, 0);
    return search.mCounts;
  }

  private static final int[][] COUNTS = counts();

  /** Construct the sequence for a given statistic. */
  protected TicTacToe(final Count count) {
    super(count == Count.WINS ? 1 : 0, FINITE, COUNTS[count.ordinal()]);
  }
}

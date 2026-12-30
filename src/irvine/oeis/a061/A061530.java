package irvine.oeis.a061;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A061530 Number of complete "rational" games of n X n tic-tac-toe: for n &gt; 2 these are games that are a theoretical draw after each move.
 * @author Gregory Morse
 */
public class A061530 extends Sequence1 {

  private static final int WIN = -1;
  private static final int LOSS = -2;
  private int mN = 0;
  private int[] mRank;
  private int[][] mCache;
  private boolean[] mWon;

  // Rank the current player's subset of the occupied squares among
  // subsets of the same size, avoiding an array of 3^(n^2) positions.
  private int index(final int occupied, int player) {
    int mask = 0;
    while (player != 0) {
      final int bit = player & -player;
      mask |= 1 << Integer.bitCount(occupied & (bit - 1));
      player ^= bit;
    }
    return mRank[mask];
  }

  // Positive values count optimal drawing continuations. A position
  // with a winning move cannot occur on a rational draw.
  private long play(final int player, final int other, final int free) {
    if (free == 0) {
      return 1;
    }
    final int left = Integer.bitCount(free);
    final int key = left <= 12 ? index(player | other, player) : 0;
    if (left <= 12 && mCache[free][key] != 0) {
      return mCache[free][key];
    }
    long draws = 0;
    for (int moves = free; moves != 0; moves &= moves - 1) {
      final int bit = moves & -moves;
      final int next = player | bit;
      final long reply = mWon[next] ? LOSS : play(other, next, free ^ bit);
      if (reply == LOSS) {
        draws = WIN;
        break;
      }
      if (reply > 0) {
        draws = Math.addExact(draws, reply);
      }
    }
    final long result = draws == 0 ? LOSS : draws;
    if (left <= 12) {
      mCache[free][key] = Math.toIntExact(result);
    }
    return result;
  }

  @Override
  public Z next() {
    final int n = ++mN;
    if (n <= 2) {
      // Every order of the squares gives rational play until the win.
      return Functions.FACTORIAL.z(n * n);
    }
    if (n > 4) {
      throw new UnsupportedOperationException();
    }
    final int cells = n * n;
    final int limit = 1 << cells;
    final int[] lines = new int[2 * n + 2];
    for (int i = 0; i < n; ++i) {
      for (int j = 0; j < n; ++j) {
        lines[i] |= 1 << (i * n + j);
        lines[n + j] |= 1 << (i * n + j);
      }
      lines[2 * n] |= 1 << (i * n + i);
      lines[2 * n + 1] |= 1 << (i * n + n - 1 - i);
    }
    mWon = new boolean[limit];
    mCache = new int[limit][];
    mRank = new int[limit];
    final int[] ranks = new int[cells + 1];
    for (int mask = 0; mask < limit; ++mask) {
      final int size = Integer.bitCount(mask);
      mRank[mask] = ranks[size]++;
      for (final int line : lines) {
        if ((mask & line) == line) {
          mWon[mask] = true;
          break;
        }
      }
      // Even 12! continuations still fit in a signed int.
      if (size <= 12) {
        final int used = cells - size;
        mCache[mask] = new int[Binomial.binomial(used, used / 2).intValueExact()];
      }
    }
    final long count = play(0, 0, limit - 1);
    mCache = null;
    return Z.valueOf(count);
  }
}

package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A269417 Number of Go games on n X n board with no repeating position and suicide allowed.
 * @author Georg Fischer
 */
public class A269417 extends Sequence0 {

  private int mN = -1;
  private long[] mMoves;
  private long[] mKeys;
  private long[] mValues;

  private int alive(final int stones, final int enemy) {
    final int free = (1 << (mN * mN)) - 1 - stones - enemy;
    int reach = free;
    int old;
    do {
      old = reach;
      for (int i = 0; i < mN * mN; ++i) {
        if ((reach & (1 << i)) != 0) {
          for (int j = 0; j < mN * mN; ++j) {
            if (Math.abs(i / mN - j / mN) + Math.abs(i % mN - j % mN) == 1) {
              reach |= stones & (1 << j);
            }
          }
        }
      }
    } while (old != reach);
    return reach & stones;
  }

  private int graph() {
    final int cells = mN * mN;
    final int mask = (1 << cells) - 1;
    final int[] index = new int[1 << (2 * cells)];
    final int[] boards = new int[Long.SIZE];
    mMoves = new long[Long.SIZE];
    int size = 1;
    for (int i = 0; i < size; ++i) {
      final int board = boards[i];
      // A pass before a move permits either color to play.
      for (int shift = 0; shift <= cells; shift += cells) {
        for (int bit = 1; bit <= mask; bit <<= 1) {
          if (((board | (board >>> cells)) & bit) == 0) {
            final int played = ((board >>> shift) & mask) | bit;
            final int other = alive((board >>> (cells - shift)) & mask, played);
            final int next = (alive(played, other) << shift) | (other << (cells - shift));
            if (next != 0 && next != board) {
              if (index[next] == 0) {
                index[next] = size;
                boards[size++] = next;
              }
              mMoves[i] |= 1L << index[next];
            }
          }
        }
      }
    }
    return size;
  }

  private long count(final int v, final long free) {
    final long moves = mMoves[v] & free;
    if (moves == 0) {
      return 1;
    }
    // Discard inaccessible positions to merge equivalent continuations.
    long reachable = moves;
    long todo = moves;
    while (todo != 0) {
      final long add = mMoves[Long.numberOfTrailingZeros(todo)] & free & ~reachable;
      reachable |= add;
      todo = (todo & (todo - 1)) | add;
    }
    final long key = (reachable << 6) | v;
    final int slot = (int) ((key * 0x9E3779B97F4A7C15L) >>> 42);
    if (mKeys[slot] == key) {
      return mValues[slot];
    }
    long sum = 1;
    for (long t = moves; t != 0; t &= t - 1) {
      sum += count(Long.numberOfTrailingZeros(t), reachable ^ Long.lowestOneBit(t));
    }
    mKeys[slot] = key;
    mValues[slot] = sum;
    return sum;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    if (mN > 2) {
      throw new UnsupportedOperationException();
    }
    final int size = graph();
    if (size == 1) {
      return Z.ONE;
    }
    mKeys = new long[1 << 22];
    mValues = new long[mKeys.length];
    // All first moves are equivalent by symmetry on a 2 X 2 board.
    final long games = 1 + Long.bitCount(mMoves[0]) * count(1, (1L << size) - 4);
    mKeys = null;
    mValues = null;
    return Z.valueOf(games);
  }
}

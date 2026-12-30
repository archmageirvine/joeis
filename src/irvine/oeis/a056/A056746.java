package irvine.oeis.a056;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A056746 Number of raw solutions to Hi-Q puzzle with n holes on a side, any initial peg removed.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A056746 extends Sequence1 {

  /** Restrictions on the final peg. */
  protected enum Finish { ANY, TOP, VACANCY }

  private final Finish mFinish;
  private int mN = 0;

  protected A056746(final Finish finish) {
    mFinish = finish;
  }

  /** Construct the sequence. */
  public A056746() {
    this(Finish.ANY);
  }

  private static long bit(final int row, final int col) {
    return 1L << (row * (row + 1) / 2 + col);
  }

  private static final class Search {
    private final List<long[]> mMoves = new ArrayList<>();
    private final Map<Long, Z> mMemo = new HashMap<>();
    private final long mTarget;

    private Search(final int n, final long target) {
      mTarget = target;
      for (int r = 0; r < n; ++r) {
        for (int c = 0; c <= r; ++c) {
          if (c + 2 <= r) {
            add(bit(r, c), bit(r, c + 1), bit(r, c + 2));
          }
          if (r + 2 < n) {
            add(bit(r, c), bit(r + 1, c), bit(r + 2, c));
            add(bit(r, c), bit(r + 1, c + 1), bit(r + 2, c + 2));
          }
        }
      }
    }

    private void add(final long a, final long b, final long c) {
      mMoves.add(new long[] {a | b | c, a | b, b | c});
    }

    private Z count(final long board) {
      if (Long.bitCount(board) == 1) {
        return (mTarget & board) != 0 ? Z.ONE : Z.ZERO;
      }
      final Z cached = mMemo.get(board);
      if (cached != null) {
        return cached;
      }
      Z sum = Z.ZERO;
      for (final long[] move : mMoves) {
        final long pegs = board & move[0];
        if (pegs == move[1] || pegs == move[2]) {
          sum = sum.add(count(board ^ move[0]));
        }
      }
      mMemo.put(board, sum);
      return sum;
    }
  }

  @Override
  public Z next() {
    ++mN;
    final int size = mN * (mN + 1) / 2;
    if (size >= Long.SIZE) {
      throw new UnsupportedOperationException();
    }
    final long full = (1L << size) - 1;
    // Complementing every board and reversing a play swaps its endpoints.
    final Search any = new Search(mN, full);
    if (mFinish == Finish.TOP) {
      return any.count(full ^ 1);
    }
    Z total = Z.ZERO;
    // Only one starting hole per orbit of the six board symmetries.
    for (int i = 0; 3 * i < mN; ++i) {
      for (int j = i; i + 2 * j < mN; ++j) {
        final int k = mN - 1 - i - j;
        final int mult = i == k ? 1 : i == j || j == k ? 3 : 6;
        final long hole = bit(i + j, i);
        final Search search = mFinish == Finish.ANY ? any : new Search(mN, hole);
        total = total.add(search.count(full ^ hole).multiply(mult));
      }
    }
    return total;
  }
}

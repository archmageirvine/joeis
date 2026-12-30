package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Access costs for a self-organizing list requested in composition order.
 * @author Gregory Morse
 */
public class SelfOrganizingListSequence extends AbstractSequence {

  /** How to reposition a requested element. */
  public enum Rule {
    /** Move to front. */
    FRONT,
    /** Exchange with the preceding element. */
    TRANSPOSE,
    /** Decreasing frequency, breaking ties by recency. */
    FREQUENCY,
    /** Halve the position, rounding up. */
    HALF,
    /** Move ahead by the row index in an antidiagonal array. */
    MOVE_AHEAD
  }

  private final Rule mRule;
  private final boolean mLast;
  private Z mRank;
  private int mDiagonal = -1;
  private int mRow = 0;

  /**
   * Construct the sequence.
   * @param rule list update rule
   * @param last return the last cost rather than their sum
   */
  protected SelfOrganizingListSequence(final Rule rule, final boolean last) {
    super(last && rule != Rule.MOVE_AHEAD ? 1 : 0);
    mRule = rule;
    mLast = last;
    mRank = last ? Z.ZERO : Z.NEG_ONE;
  }

  private int destination(final int pos, final int[] list, final int[] counts) {
    switch (mRule) {
      case FRONT:
        return 0;
      case TRANSPOSE:
        return Math.max(0, pos - 1);
      case HALF:
        return pos / 2;
      case MOVE_AHEAD:
        return Math.max(0, pos - mRow);
      case FREQUENCY:
        final int count = ++counts[list[pos]];
        int k = pos;
        while (k > 0 && counts[list[k - 1]] <= count) {
          --k;
        }
        return k;
      default:
        throw new UnsupportedOperationException();
    }
  }

  @Override
  public Z next() {
    if (mRule == Rule.MOVE_AHEAD) {
      if (++mRow > mDiagonal) {
        ++mDiagonal;
        mRow = 0;
      }
      mRank = Z.valueOf(mDiagonal - mRow + (mLast ? 1 : 0));
    } else {
      mRank = mRank.add(1);
    }
    final int[] requests = CompositionRankFilter.composition(mRank);
    final int[] list = new int[Arrays.stream(requests).max().orElse(0)];
    final int[] counts = new int[list.length + 1];
    for (int k = 0; k < list.length; ++k) {
      list[k] = k + 1;
    }
    long cost = 0;
    for (final int x : requests) {
      int pos = 0;
      while (list[pos] != x) {
        ++pos;
      }
      cost = (mLast ? 0 : cost) + pos + 1;
      final int dest = destination(pos, list, counts);
      System.arraycopy(list, dest, list, dest + 1, pos - dest);
      list[dest] = x;
    }
    return Z.valueOf(cost);
  }
}

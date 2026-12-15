package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Binary strips with a prescribed number of exceptions to a neighbor rule.
 * @author Gregory Morse
 */
public class NeighborExceptionSequence extends KingNeighborArray {

  private final int mWidth;
  private final int mSize;
  private final int mStep;
  private final int mExceptions;
  private final int mPairs;
  private final int[][] mTransitions;
  private final int[] mBottomCost;
  private Z[] mCounts;

  /**
   * Construct the sequence.
   * @param width strip width
   * @param dirs neighbor directions
   * @param equal count like neighbors rather than unlike neighbors
   * @param onesOnly check only occupied cells, otherwise fix the upper left cell to zero
   * @param exceptions required number of exceptions
   * @param allowed allowed counts at ordinary cells
   */
  protected NeighborExceptionSequence(final int width, final Directions dirs, final boolean equal, final boolean onesOnly, final int exceptions, final int... allowed) {
    super(width, dirs, equal, onesOnly, allowed);
    if (exceptions < 0 || exceptions > 2) {
      throw new IllegalArgumentException();
    }
    mWidth = width;
    mSize = 1 << width;
    mStep = onesOnly ? 1 : 2;
    mExceptions = exceptions;
    mPairs = mSize * mSize / mStep;
    mTransitions = new int[mPairs][];
    mBottomCost = new int[mPairs];
  }

  private int cost(final int above, final int row, final int below) {
    int count = 0;
    for (int c = 0; c < mWidth; ++c) {
      if (!accepts(above, row, below, c)) {
        ++count;
      }
    }
    return count;
  }

  // The new row settles all neighbor counts in the immediately preceding row.
  private int[] transitions(final int above, final int row) {
    final int[] next = new int[mSize];
    int k = 0;
    for (int below = 0; below < mSize; ++below) {
      final int extra = cost(above, row, below);
      if (extra <= mExceptions) {
        next[k++] = extra * mPairs + state(row, below);
      }
    }
    return Arrays.copyOf(next, k);
  }

  @Override
  public Z next() {
    Z total = Z.ZERO;
    final Z[] next = new Z[(mExceptions + 1) * mPairs];
    if (mCounts == null) {
      for (int row = 0; row < mSize; row += mStep) {
        if (cost(-1, row, -1) == mExceptions) {
          total = total.add(1);
        }
        for (final int target : transitions(-1, row)) {
          add(next, target, Z.ONE);
        }
      }
    } else {
      for (int i = 0; i < mCounts.length; ++i) {
        final Z count = mCounts[i];
        if (count != null) {
          final int pair = i % mPairs;
          final int offset = i - pair;
          if (mTransitions[pair] == null) {
            final int above = pair >>> mWidth;
            final int row = pair & (mSize - 1);
            mTransitions[pair] = transitions(above, row);
            mBottomCost[pair] = cost(above, row, -1);
          }
          if (i / mPairs + mBottomCost[pair] == mExceptions) {
            total = total.add(count);
          }
          for (final int target : mTransitions[pair]) {
            if (offset + target < next.length) {
              add(next, offset + target, count);
            }
          }
        }
      }
    }
    mCounts = next;
    return total;
  }
}

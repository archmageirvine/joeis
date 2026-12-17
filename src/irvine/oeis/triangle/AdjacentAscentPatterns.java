package irvine.oeis.triangle;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Distribution of a vincular pattern consisting of an adjacent ascent and a later letter.
 * @author Gregory Morse
 */
public class AdjacentAscentPatterns extends AbstractSequence {

  /** Position of the later letter relative to the ascent. */
  protected enum Position {
    /** 23-1. */
    BELOW,
    /** 13-2. */
    BETWEEN,
    /** 12-3. */
    ABOVE
  }

  private final Position mPosition;
  /** Read the triangle by rows. */
  protected static final int ROWS = -1;
  /** Extract the main diagonal. */
  protected static final int DIAGONAL = -2;
  private final int mColumn;
  private int mLimit;
  private Z[][] mCounts = {{Z.ONE}};
  private Z[] mRow = {Z.ONE};
  private int mN = -1;
  private int mK = 0;

  /**
   * Construct the distribution by rows or a column of it.
   * @param offset first index
   * @param position relative position of the third letter
   * @param column number of occurrences, or ROWS or DIAGONAL
   */
  protected AdjacentAscentPatterns(final int offset, final Position position, final int column) {
    super(offset);
    mPosition = position;
    mColumn = column;
    mLimit = Math.max(1, column);
    while (mN < offset - 1) {
      advance();
    }
  }

  private void advance() {
    if (++mN <= 1) {
      return;
    }
    final int max = mColumn == ROWS ? Math.toIntExact((long) (mN - 1) * (mN - 2) / 2) : mLimit;
    final Z[][] next = new Z[mN][max + 1];
    // Prepend rank i to a suffix starting with rank j (both zero based).
    // For j < i this is a descent and creates no new occurrences.
    Arrays.fill(next[0], Z.ZERO);
    for (int i = 1; i < mN; ++i) {
      for (int k = 0; k <= max; ++k) {
        next[i][k] = k < mCounts[i - 1].length ? next[i - 1][k].add(mCounts[i - 1][k]) : Z.ZERO;
      }
    }
    // For j >= i the ascent has i smaller, j-i intermediate and n-2-j larger
    // letters to its right. Accumulate the corresponding shifted suffix sums.
    final Z[] sum = new Z[max + 1];
    Arrays.fill(sum, Z.ZERO);
    for (int i = mN - 2; i >= 0; --i) {
      final int shift = mPosition == Position.ABOVE ? mN - 2 - i : 0;
      for (int k = max; k >= 0; --k) {
        if (mPosition == Position.BETWEEN) {
          sum[k] = k == 0 ? Z.ZERO : sum[k - 1];
        }
        if (k >= shift && k - shift < mCounts[i].length) {
          sum[k] = sum[k].add(mCounts[i][k - shift]);
        }
        final int index = mPosition == Position.BELOW ? k + i : k;
        if (index <= max) {
          next[i][index] = next[i][index].add(sum[k]);
        }
      }
    }
    mCounts = next;
    mRow = new Z[max + 1];
    Arrays.fill(mRow, Z.ZERO);
    final int first = mColumn == DIAGONAL ? mN : Math.max(0, mColumn);
    final int last = mColumn == ROWS ? max : first;
    for (final Z[] row : next) {
      for (int k = first; k <= last; ++k) {
        mRow[k] = mRow[k].add(row[k]);
      }
    }
    if (mColumn == ROWS) {
      int end = max;
      while (mRow[end].isZero()) {
        --end;
      }
      mRow = Arrays.copyOf(mRow, end + 1);
    }
  }

  @Override
  public Z next() {
    if (mColumn == DIAGONAL && mN == mLimit) {
      // Higher coefficients do not affect lower ones. Double the precision
      // and rebuild the truncated distribution only when it is exhausted.
      mLimit = Math.multiplyExact(mLimit, 2);
      final int n = mN;
      mN = 1;
      mCounts = new Z[][] {{Z.ONE}};
      while (mN < n) {
        advance();
      }
    }
    if (mColumn != ROWS) {
      advance();
      final int k = mColumn == DIAGONAL ? mN : mColumn;
      return k < mRow.length ? mRow[k] : Z.ZERO;
    }
    if (mN < 0 || mK >= mRow.length) {
      advance();
      mK = 0;
    }
    return mRow[mK++];
  }
}

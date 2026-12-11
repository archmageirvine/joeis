package irvine.oeis.base;

import java.util.function.IntPredicate;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.base.DyckPathPattern.Mode;

/**
 * Distribution of the number of occurrences of a step pattern in Dyck paths.
 * @author Gregory Morse
 */
public class DyckPathPatternTriangle extends AbstractSequence {
  private final DyckPathPattern mFixed;
  private final int mFirstColumn;
  private final int mStart;
  private final int mPeriod;
  private int mN;
  private int mK = 0;
  private int mBound = 0;
  private Z[] mRow = {};

  /**
   * Construct the triangle for a fixed pattern, with a prescribed row length.
   * @param pattern step pattern in U and D
   * @param start shift for the last column
   * @param period divisor for the last column
   */
  protected DyckPathPatternTriangle(final String pattern, final int start, final int period) {
    this(0, pattern, start, period, -1, Mode.DYCK);
  }

  /**
   * Construct the distribution for a fixed pattern and selected paths.
   * @param offset first row and sequence offset
   * @param pattern step pattern in U and D
   * @param start shift for the last column
   * @param period divisor for the last column, or 0 to emit only column 0
   * @param level starting height of a counted occurrence, or -1 for any height
   * @param mode path type
   */
  protected DyckPathPatternTriangle(final int offset, final String pattern, final int start, final int period, final int level, final Mode mode) {
    this(offset, pattern, 0, start, period, h -> level < 0 || h == level, mode);
  }

  /**
   * Construct the distribution with a first column and a test at the start of each occurrence.
   * @param offset first row and sequence offset
   * @param pattern step pattern in U and D
   * @param firstColumn first column of every row
   * @param start shift for the last column
   * @param period divisor for the last column, or 0 to emit only column 0
   * @param startHeight accepted starting heights of counted occurrences
   * @param mode path type
   */
  protected DyckPathPatternTriangle(final int offset, final String pattern, final int firstColumn, final int start, final int period,
                                    final IntPredicate startHeight, final Mode mode) {
    super(offset);
    mN = offset - 1;
    mFixed = new DyckPathPattern(DyckPathPattern.binary(pattern), period == 0 ? 0 : -1, startHeight, mode);
    mFirstColumn = firstColumn;
    mStart = start;
    mPeriod = period;
  }

  /**
   * Construct the triangle for the step pattern given by the binary expansion of the semilength.
   */
  protected DyckPathPatternTriangle() {
    super(0);
    mN = -1;
    mFixed = null;
    mFirstColumn = 0;
    mStart = 0;
    mPeriod = 0;
  }

  @Override
  public Z next() {
    if (mK == mBound) {
      ++mN;
      mK = mFirstColumn;
      mRow = mFixed == null ? DyckPathPattern.distribution(mN, mN) : mFixed.row(mN);
      mBound = mFixed == null ? mRow.length : (mPeriod == 0 ? 1 : 1 + Math.max(mFirstColumn, (mN - mStart) / mPeriod));
    }
    final int k = mK++;
    return k < mRow.length ? mRow[k] : Z.ZERO;
  }
}

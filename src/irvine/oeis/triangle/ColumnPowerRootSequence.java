package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * Coefficients before taking a power in a column-generating-function triangle.
 * @author Gregory Morse
 */
public class ColumnPowerRootSequence extends Sequence0 {

  private final Sequence mTriangle;
  private final int mColumn;
  private final boolean mCurrentRow;
  private int mN = -1;
  private int mRow = -1;

  /**
   * Construct the coefficient sequence.
   * @param triangle flattened triangle
   * @param column the column that is a power of this series
   * @param currentRow whether to use the current or preceding row for positive-degree coefficients
   */
  protected ColumnPowerRootSequence(final Sequence triangle, final int column, final boolean currentRow) {
    mTriangle = triangle;
    mColumn = column;
    mCurrentRow = currentRow;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final int target = mColumn + mN - (mCurrentRow ? 0 : 1);
    final int start = mColumn + (mCurrentRow ? 1 : 0);
    Z sum = Z.ZERO;
    while (mRow < target) {
      ++mRow;
      for (int k = 0; k <= mRow; ++k) {
        final Z value = mTriangle.next();
        if (mRow == target && k >= start) {
          sum = sum.add(value);
        }
      }
    }
    return sum;
  }
}

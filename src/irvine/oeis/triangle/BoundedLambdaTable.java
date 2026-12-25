package irvine.oeis.triangle;

import java.util.function.BiFunction;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;

/**
 * An irregular row table with a fixed first column and an optional row stride.
 * @author Gregory Morse
 */
public abstract class BoundedLambdaTable extends LambdaTable {

  private final int mFirstRow;
  private final int mRowStep;
  private final int mFirstColumn;
  private final IntUnaryOperator mLastColumn;

  private static int row(final int first, final int step, final int index) {
    return Math.addExact(first, Math.multiplyExact(step, index));
  }

  /**
   * Construct the table.
   * @param offset flat sequence offset
   * @param firstRow first row index
   * @param rowStep positive difference between consecutive row indices
   * @param firstColumn first column index in each row
   * @param lastColumn inclusive upper column bound
   * @param term expression for a valid coordinate
   */
  protected BoundedLambdaTable(final int offset, final int firstRow, final int rowStep, final int firstColumn,
                               final IntUnaryOperator lastColumn, final BiFunction<Integer, Integer, Z> term) {
    super(offset, 0, n -> new Integer[] {firstColumn, lastColumn.applyAsInt(row(firstRow, rowStep, n))},
      (n, k) -> term.apply(row(firstRow, rowStep, n), k));
    if (rowStep <= 0) {
      throw new IllegalArgumentException("The row step must be positive.");
    }
    mFirstRow = firstRow;
    mRowStep = rowStep;
    mFirstColumn = firstColumn;
    mLastColumn = lastColumn;
  }

  @Override
  public Integer[] getColumnRange(final int n) {
    if (n < mFirstRow || (n - (long) mFirstRow) % mRowStep != 0) {
      return new Integer[] {0, -1};
    }
    return new Integer[] {mFirstColumn, mLastColumn.applyAsInt(n)};
  }

  @Override
  public Z a(final long n, final long k) {
    if (n < mFirstRow || (n - mFirstRow) % mRowStep != 0) {
      return Z.ZERO;
    }
    final Integer[] range = getColumnRange(Math.toIntExact(n));
    if (k < range[0] || k > range[1]) {
      return Z.ZERO;
    }
    return mLambda.apply(Math.toIntExact((n - mFirstRow) / mRowStep), Math.toIntExact(k));
  }
}

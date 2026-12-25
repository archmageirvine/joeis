package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Coefficient rows of a bivariate rational generating function whose denominator is 1 at x=0.
 * @author Gregory Morse
 */
public class BivariateRationalRows extends AbstractSequence implements DirectArray {

  private final int mFirstRow;
  private final int mFirstColumn;
  private final IntUnaryOperator mLastColumn;
  private final int[][] mNumerator;
  private final int[][] mDenominator;
  private final List<Z[]> mRows = new ArrayList<>();
  private int mN;
  private int mK;

  /**
   * Create a table, omitting trailing zeros in each row.
   * @param offset flat offset
   * @param firstRow first row index
   * @param firstColumn first column index
   * @param numerator triples giving powers of x and y and the coefficient
   * @param denominator triples giving powers of x and y and the coefficient, beginning with the constant
   */
  protected BivariateRationalRows(final int offset, final int firstRow, final int firstColumn,
                                  final int[][] numerator, final int[][] denominator) {
    this(offset, firstRow, firstColumn, null, numerator, denominator);
  }

  /**
   * Create a table with an explicit row bound.
   * @param offset flat offset
   * @param firstRow first row index
   * @param firstColumn first column index
   * @param lastColumn inclusive upper column bound of each row
   * @param numerator triples giving powers of x and y and the coefficient
   * @param denominator triples giving powers of x and y and the coefficient, beginning with the constant
   */
  protected BivariateRationalRows(final int offset, final int firstRow, final int firstColumn, final IntUnaryOperator lastColumn,
                                  final int[][] numerator, final int[][] denominator) {
    super(offset);
    mFirstRow = firstRow;
    mFirstColumn = firstColumn;
    mLastColumn = lastColumn;
    mNumerator = numerator;
    mDenominator = denominator;
    mN = firstRow;
    mK = firstColumn;
  }

  private Z[] computeRow(final int n) {
    int degree = 0;
    for (final int[] term : mNumerator) {
      if (term[0] == n) {
        degree = Math.max(degree, term[1]);
      }
    }
    for (int i = 1; i < mDenominator.length; ++i) {
      final int[] term = mDenominator[i];
      if (term[0] <= n) {
        degree = Math.max(degree, mRows.get(n - term[0]).length - 1 + term[1]);
      }
    }
    final Z[] row = new Z[degree + 1];
    Arrays.fill(row, Z.ZERO);
    for (final int[] term : mNumerator) {
      if (term[0] == n) {
        row[term[1]] = Z.valueOf(term[2]);
      }
    }
    for (int i = 1; i < mDenominator.length; ++i) {
      final int[] term = mDenominator[i];
      if (term[0] <= n) {
        final Z[] prev = mRows.get(n - term[0]);
        for (int j = 0; j < prev.length; ++j) {
          row[j + term[1]] = row[j + term[1]].subtract(prev[j].multiply(term[2]));
        }
      }
    }
    while (degree > 0 && row[degree].isZero()) {
      --degree;
    }
    return degree + 1 == row.length ? row : Arrays.copyOf(row, degree + 1);
  }

  private Z[] row(final int n) {
    while (mRows.size() <= n) {
      mRows.add(computeRow(mRows.size()));
    }
    return mRows.get(n);
  }

  @Override
  public Z a(final long n, final long k) {
    if (n < mFirstRow || k < mFirstColumn || (mLastColumn != null && k > mLastColumn.applyAsInt(Math.toIntExact(n)))) {
      return Z.ZERO;
    }
    final Z[] row = row(Math.toIntExact(n));
    return k < row.length ? row[(int) k] : Z.ZERO;
  }

  @Override
  public Z next() {
    while (true) {
      final Z[] row = row(mN);
      final int last = mLastColumn == null ? row.length - 1 : mLastColumn.applyAsInt(mN);
      if (mK <= last) {
        final int k = mK++;
        return k < row.length ? row[k] : Z.ZERO;
      }
      ++mN;
      mK = mFirstColumn;
    }
  }
}

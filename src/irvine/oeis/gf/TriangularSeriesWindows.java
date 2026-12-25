package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Coefficient sums of powers of a triangular-exponent series over consecutive triangular windows.
 * @author Gregory Morse
 */
public class TriangularSeriesWindows extends AbstractSequence {

  /** Projection from the power-by-window table. */
  protected enum Projection {
    /** Read the table by antidiagonals. */
    TABLE,
    /** Read one row of the table. */
    ROW,
    /** Read the main diagonal. */
    DIAGONAL,
    /** Sum successive antidiagonals. */
    SUM
  }

  private final boolean mShifted;
  private final Projection mProjection;
  private final int mPower;
  private final List<List<Z>> mRows = new ArrayList<>();
  private int mN;
  private int mRow = 0;

  /**
   * Construct the coefficient sequence.
   * @param offset first sequence index
   * @param shifted use exponents triangular(j+1)-1 instead of triangular(j)
   * @param projection selected table projection
   * @param power fixed power for the row projection
   */
  protected TriangularSeriesWindows(final int offset, final boolean shifted, final Projection projection, final int power) {
    super(offset);
    mShifted = shifted;
    mProjection = projection;
    mPower = power;
    mN = projection == Projection.TABLE ? 0 : offset - 1;
  }

  private static int triangular(final int n) {
    return Math.toIntExact(n * (n + 1L) / 2);
  }

  private Z window(final int power, final int col) {
    if (col == 0 || power == 1) {
      return Z.ONE;
    }
    if (power == 0) {
      return Z.ZERO;
    }
    final int lo = triangular(col);
    final int hi = lo + col;
    final List<Z> coeffs;
    if (mProjection == Projection.DIAGONAL) {
      coeffs = new ArrayList<>(hi + 1);
      coeffs.add(Z.ONE);
    } else {
      while (mRows.size() <= power) {
        final List<Z> row = new ArrayList<>();
        row.add(Z.ONE);
        mRows.add(row);
      }
      coeffs = mRows.get(power);
    }
    // P(x) (P(x)^r)' = r P'(x) P(x)^r.
    for (int n = coeffs.size(); n <= hi; ++n) {
      Z c = Z.ZERO;
      for (int j = 1, e = mShifted ? 2 : 1; e <= n; e += ++j + (mShifted ? 1 : 0)) {
        c = c.add(coeffs.get(n - e).multiply((power + 1L) * e - n));
      }
      coeffs.add(c.divide(n));
    }
    Z sum = Z.ZERO;
    for (int n = lo; n <= hi; ++n) {
      sum = sum.add(coeffs.get(n));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (mProjection == Projection.TABLE) {
      if (++mRow > mN) {
        ++mN;
        mRow = 1;
      }
      return window(mN + 1 - mRow, mRow - 1);
    }
    ++mN;
    if (mProjection == Projection.ROW) {
      return window(mPower, mN);
    }
    if (mProjection == Projection.DIAGONAL) {
      return window(mN + 1, mN);
    }
    Z sum = Z.ZERO;
    final int diagonal = mN + (mShifted ? 1 : 0);
    for (int k = 0; k < diagonal; ++k) {
      sum = sum.add(window(diagonal - k, k));
    }
    return sum;
  }
}

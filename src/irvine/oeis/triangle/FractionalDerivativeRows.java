package irvine.oeis.triangle;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Coefficient rows of alternating fractional-power derivative operators.
 * @author Gregory Morse
 */
public class FractionalDerivativeRows extends AbstractSequence {

  private final int mDenominator;
  private final int mStep;
  private Z[] mRow = {Z.ONE};
  private int mOrder = 0;
  private int mColumn = 0;

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param denominator denominator of the fractional powers
   * @param firstOrder initial derivative order
   * @param step increment in order between rows
   */
  protected FractionalDerivativeRows(final int offset, final int denominator, final int firstOrder, final int step) {
    super(offset);
    mDenominator = denominator;
    mStep = step;
    for (int k = 0; k < firstOrder; ++k) {
      advance();
    }
  }

  private void advance() {
    // At odd order the lowest derivative increases by one. At even order
    // the previous powers have fractional part 1/q; multiplication by q
    // clears the denominator in the product rule.
    final boolean even = (++mOrder & 1) == 0;
    final Z[] row = new Z[mRow.length + (even ? 1 : 0)];
    Arrays.fill(row, Z.ZERO);
    for (int k = 0; k < mRow.length; ++k) {
      if (even) {
        row[k] = row[k].add(mRow[k].multiply((long) mDenominator * k + 1));
        row[k + 1] = row[k + 1].add(mRow[k].multiply(mDenominator));
      } else {
        if (k > 0) {
          row[k - 1] = row[k - 1].add(mRow[k].multiply(k));
        }
        row[k] = row[k].add(mRow[k]);
      }
    }
    mRow = row;
  }

  @Override
  public Z next() {
    if (mColumn == mRow.length) {
      for (int j = 0; j < mStep; ++j) {
        advance();
      }
      mColumn = 0;
    }
    return mRow[mColumn++];
  }
}

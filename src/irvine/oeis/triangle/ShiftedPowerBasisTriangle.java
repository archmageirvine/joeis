package irvine.oeis.triangle;

import java.util.function.IntToLongFunction;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Expand successive truncations of a series in the monic basis (x + s(k))^k.
 * @author Gregory Morse
 */
public class ShiftedPowerBasisTriangle extends CompletedRowTriangle {

  private final IntToLongFunction mShift;
  private final IntToLongFunction mCoefficient;

  protected ShiftedPowerBasisTriangle(final IntToLongFunction shift, final IntToLongFunction coefficient) {
    setOffset(0);
    mShift = shift;
    mCoefficient = coefficient;
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    for (int k = 0; k <= n; ++k) {
      row[k] = Z.valueOf(mCoefficient.applyAsLong(k));
    }
    for (int k = n; k > 0; --k) {
      final long shift = mShift.applyAsLong(k);
      Z term = row[k];
      for (int j = k - 1; j >= 0; --j) {
        term = term.multiply(shift);
        row[j] = row[j].subtract(term.multiply(Binomial.binomial(k, j)));
      }
    }
    return row;
  }
}

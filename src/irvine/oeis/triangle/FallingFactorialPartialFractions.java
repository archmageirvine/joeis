package irvine.oeis.triangle;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Numerator rows and common denominators of partial fractions of generalized Stirling column series.
 * @author Gregory Morse
 */
public class FallingFactorialPartialFractions extends Sequence1 {

  private final int mDegree;
  private final boolean mDenominators;
  private Z[] mRow = new Z[0];
  private int mN = 0;
  private int mColumn = 0;
  private Z mDenominator = Z.ONE;

  /**
   * Construct the sequence.
   * @param degree number of factors in the Stirling weights
   * @param denominators return only the common denominator of each row
   */
  protected FallingFactorialPartialFractions(final int degree, final boolean denominators) {
    mDegree = degree;
    mDenominators = denominators;
  }

  private void advance() {
    final Z[] w = new Z[++mN];
    for (int k = 0; k < mN; ++k) {
      w[k] = FallingFactorialStirlingTriangle.weight(k + 1, mDegree);
    }
    final Q[] coefficients = new Q[mN];
    mDenominator = Z.ONE;
    for (int k = 0; k < mN; ++k) {
      Z den = Z.ONE;
      for (int j = 0; j < mN; ++j) {
        if (j != k) {
          den = den.multiply(w[k].subtract(w[j]));
        }
      }
      coefficients[k] = new Q(w[k].pow(mN - 1), den);
      mDenominator = Functions.LCM.z(mDenominator, coefficients[k].den());
    }
    if (!mDenominators) {
      mRow = new Z[mN];
      for (int k = 0; k < mN; ++k) {
        mRow[k] = mDenominator.divide(coefficients[k].den()).multiply(coefficients[k].num());
      }
      mColumn = 0;
    }
  }

  @Override
  public Z next() {
    if (mDenominators) {
      advance();
      return mDenominator;
    }
    if (mColumn == mRow.length) {
      advance();
    }
    return mRow[mColumn++];
  }
}

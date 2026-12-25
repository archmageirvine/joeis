package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Coefficients of xB(x), where B^p = B(x^p) + p*x*C(x).
 * The second term uses either C(x) = B^(p+1) or C(x) = B(x^(p+1)).
 * @author Gregory Morse
 */
public class MonomialPowerIdentitySequence extends Sequence1 {

  private final int mPower;
  private final int mMaxPower;
  private final boolean mSubstitute;
  private final List<Z[]> mCoeffs = new ArrayList<>();

  /**
   * Construct the series with B(0)=1.
   * @param power exponent on the left
   * @param substitute use a substitution rather than a power in the second term
   */
  protected MonomialPowerIdentitySequence(final int power, final boolean substitute) {
    mPower = power;
    mSubstitute = substitute;
    mMaxPower = substitute ? power : power + 1;
  }

  @Override
  public Z next() {
    final int n = mCoeffs.size();
    final Z[] row = new Z[mMaxPower];
    if (n == 0) {
      Arrays.fill(row, Z.ONE);
    } else {
      Z rhs = n % mPower == 0 ? mCoeffs.get(n / mPower)[0] : Z.ZERO;
      if (mSubstitute) {
        if ((n - 1) % (mPower + 1) == 0) {
          rhs = rhs.add(mCoeffs.get((n - 1) / (mPower + 1))[0].multiply(mPower));
        }
      } else {
        rhs = rhs.add(mCoeffs.get(n - 1)[mPower].multiply(mPower));
      }
      // Temporarily set the new coefficient of B to zero.
      row[0] = Z.ZERO;
      for (int k = 1; k < row.length; ++k) {
        Z value = row[k - 1];
        for (int i = 1; i < n; ++i) {
          value = value.add(mCoeffs.get(i)[0].multiply(mCoeffs.get(n - i)[k - 1]));
        }
        row[k] = value;
      }
      final Z[] qr = rhs.subtract(row[mPower - 1]).divideAndRemainder(mPower);
      if (!qr[1].isZero()) {
        throw new ArithmeticException("Nonintegral series coefficient");
      }
      for (int k = 0; k < row.length; ++k) {
        row[k] = row[k].add(qr[0].multiply(k + 1));
      }
    }
    mCoeffs.add(row);
    return row[0];
  }
}

package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coefficients of A(x) = P(x)A(x^d)/Q(x), with A(0)=1 and P(0)=Q(0)=1.
 * @author Gregory Morse
 */
public class RationalSubstitutionProductSequence extends Sequence0 {

  private final int mDilation;
  private final long[] mNumerator;
  private final long[] mDenominator;
  private final List<Z> mCoefficients = new ArrayList<>();

  /**
   * Construct the series.
   * @param dilation substitution exponent d, at least two
   * @param numerator P in ascending degree order
   * @param denominator Q in ascending degree order
   */
  protected RationalSubstitutionProductSequence(final int dilation, final long[] numerator, final long[] denominator) {
    mDilation = dilation;
    mNumerator = numerator;
    mDenominator = denominator;
  }

  @Override
  public Z next() {
    final int n = mCoefficients.size();
    Z value = n == 0 ? Z.ONE : Z.ZERO;
    if (n > 0) {
      for (int j = n % mDilation; j < mNumerator.length && j <= n; j += mDilation) {
        value = value.add(mCoefficients.get((n - j) / mDilation).multiply(mNumerator[j]));
      }
      for (int j = 1; j < mDenominator.length && j <= n; ++j) {
        value = value.subtract(mCoefficients.get(n - j).multiply(mDenominator[j]));
      }
    }
    mCoefficients.add(value);
    return value;
  }
}

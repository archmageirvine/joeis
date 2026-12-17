package irvine.oeis.gf;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Logarithms of products with factors 1 + x^k/(1 +/- x) or 1/(1 - x^k/(1 +/- x)).
 * @author Gregory Morse
 */
public class GeometricFactorLogarithm extends Sequence1 {

  private final boolean mDistinct;
  private final boolean mPlus;
  private int mN = 0;

  /**
   * Construct the series.
   * @param distinct use the nonreciprocal factors
   * @param plus use 1+x in the denominator
   */
  protected GeometricFactorLogarithm(final boolean distinct, final boolean plus) {
    mDistinct = distinct;
    mPlus = plus;
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int i = 1; i <= mN; ++i) {
      // Degree j from (1 +/- x)^(-i), the remaining degree from x^(k*i).
      for (int j = mN - i; j >= 0; j -= i) {
        final Z term = Binomial.binomial(i + j - 1, j).multiply(mN).divide(i);
        sum = (mDistinct && (i & 1) == 0) ^ (mPlus && (j & 1) != 0) ? sum.subtract(term) : sum.add(term);
      }
    }
    return sum;
  }
}

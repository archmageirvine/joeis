package irvine.oeis.gf;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coefficients of bilateral sums whose contributing indices are divisors of an affine function of n.
 * @author Gregory Morse
 */
public abstract class BilateralDivisorSequence extends Sequence0 {

  private final int mSlope;
  private final int mShift;
  private final long[] mInitial;
  private long mN = -1;

  /**
   * Construct the series.
   * @param slope slope of the divisor argument
   * @param shift constant in the divisor argument
   * @param initial terms before the ordinary divisor rule applies
   */
  protected BilateralDivisorSequence(final int slope, final int shift, final long... initial) {
    mSlope = slope;
    mShift = shift;
    mInitial = initial;
  }

  /**
   * Contribution for a divisor of the argument.
   * @param divisor divisor
   * @param quotient argument divided by divisor
   * @return the contribution
   */
  protected abstract Z term(long divisor, long quotient);

  @Override
  public Z next() {
    if (++mN < mInitial.length) {
      return Z.valueOf(mInitial[(int) mN]);
    }
    final long u = mSlope * mN + mShift;
    Z total = Z.ZERO;
    for (final Z d : Jaguar.factor(u).divisors()) {
      final long k = d.longValueExact();
      total = total.add(term(k, u / k));
    }
    return total;
  }
}

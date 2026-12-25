package irvine.oeis.recur;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Even exponential generating function coefficients of powers of an implicit hyperbolic cosine.
 * @author Gregory Morse
 */
public class ImplicitCoshPower extends Sequence0 {

  private final int mPower;
  private final int mExponent;
  private int mN = -1;
  private final MemoryFunctionInt2<Z> mCoefficients = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (n == 0) {
        return Z.ONE;
      }
      // Take two derivatives, using sinh(u)^2 = cosh(u)^2 - 1.
      return get(n - 1, k + 2 * mPower).multiply((long) k * (k + mPower))
        .subtract(get(n - 1, k + 2 * mPower - 2).multiply((long) k * (k + mPower - 1)));
    }
  };

  /**
   * Construct the sequence.
   * @param power power of C in the integral defining C = cosh(integral C^power)
   * @param exponent exponent of the series C whose coefficients are returned
   */
  protected ImplicitCoshPower(final int power, final int exponent) {
    mPower = power;
    mExponent = exponent;
  }

  @Override
  public Z next() {
    return mCoefficients.get(++mN, mExponent);
  }
}

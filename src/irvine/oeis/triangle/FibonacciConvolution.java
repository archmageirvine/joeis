package irvine.oeis.triangle;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Moree's Witt transforms of the Fibonacci generating function.
 * @author Gregory Morse
 */
public final class FibonacciConvolution {
  private final boolean mTwist;
  private final MemoryFunctionInt2<Z> mPowers = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int r, final int k) {
      if (k < 0) {
        return Z.ZERO;
      }
      if (k == 0) {
        return Z.ONE;
      }
      return r == 0 ? Z.ZERO : get(r - 1, k).add(get(r, k - 1)).add(get(r, k - 2));
    }
  };

  /**
   * Choose the sign convention.
   * @param twist true for the sign-twisted transform
   */
  public FibonacciConvolution(final boolean twist) {
    mTwist = twist;
  }

  /**
   * Evaluate a coefficient of the Witt transform.
   * @param r transform index
   * @param k coefficient index, starting at one
   * @return coefficient
   */
  public Z coefficient(final int r, final int k) {
    Z total = Z.ZERO;
    for (int d = 1; d <= r; ++d) {
      if (r % d == 0 && (k - 1) % d == 0) {
        final int exponent = r / d;
        final int mu = Functions.MOBIUS.i(d);
        final int weight = mTwist && ((r + exponent) & 1) != 0 ? -mu : mu;
        if (weight != 0) {
          total = total.add(mPowers.get(exponent, (k - 1) / d).multiply(weight));
        }
      }
    }
    return total.divide(r);
  }
}

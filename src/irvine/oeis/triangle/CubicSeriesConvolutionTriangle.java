package irvine.oeis.triangle;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;

/**
 * Coefficients of successive powers of a series defined by a cubic equation.
 * @author Gregory Morse
 */
public class CubicSeriesConvolutionTriangle extends Triangle {
  private final int mWeight;
  private final MemoryFunctionInt2<Z> mPowers = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int r, final int k) {
      if (k == 0) {
        return Z.ONE;
      }
      if (r == 0) {
        return Z.ZERO;
      }
      // G = 1 + x*(G^3 + w*G^2 - w*G).
      return get(r - 1, k).add(get(r + 2, k - 1))
        .add(get(r + 1, k - 1).subtract(get(r, k - 1)).multiply(mWeight));
    }
  };

  /**
   * Choose the quadratic weight in the cubic equation.
   * @param weight quadratic weight
   */
  protected CubicSeriesConvolutionTriangle(final int weight) {
    mWeight = weight;
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mPowers.get(n - k, k);
  }
}

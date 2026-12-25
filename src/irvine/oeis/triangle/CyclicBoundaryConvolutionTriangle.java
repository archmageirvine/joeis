package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.a002.A002426;

/**
 * Triangles made by linear convolution of the preceding row with repeated boundary values.
 * @author Gregory Morse
 */
public class CyclicBoundaryConvolutionTriangle extends Triangle {
  private final int mWeight;
  private final A002426 mTrinomial;

  /**
   * Choose the coefficient and boundary convention.
   * @param weight multiplier of the preceding entry in the same column
   * @param trinomial use central trinomial coefficients at the boundaries
   */
  protected CyclicBoundaryConvolutionTriangle(final int weight, final boolean trinomial) {
    mWeight = weight;
    mTrinomial = trinomial ? new A002426() : null;
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (mTrinomial != null) {
      if (k == 0 || k == n) {
        return mTrinomial.a(n);
      }
      if (k == n - 1) {
        return mTrinomial.a(n - 1);
      }
    } else if (k == n) {
      return get(n, 0);
    }
    return get(n - 1, k).multiply(mWeight).add(k < n - 1 ? get(n - 1, k + 1) : Z.ZERO);
  }
}

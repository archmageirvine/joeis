package irvine.oeis.triangle;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Convolve an earlier row with a fixed or a Fibonacci polynomial weight.
 * @author Gregory Morse
 */
public class WeightedRowConvolutionTriangle extends Triangle {
  private final boolean mFibonacci;

  /**
   * Choose the convolution weights.
   * @param fibonacci true for Fibonacci polynomial weights, false for the natural numbers
   */
  protected WeightedRowConvolutionTriangle(final boolean fibonacci) {
    mFibonacci = fibonacci;
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    for (int j = 0; j <= Math.min(k, n - k); ++j) {
      final Z weight = mFibonacci ? Binomial.binomial(k + j, k - j) : Z.valueOf(k - j + 1);
      total = total.add(get(n - k, j).multiply(weight));
    }
    return total;
  }
}

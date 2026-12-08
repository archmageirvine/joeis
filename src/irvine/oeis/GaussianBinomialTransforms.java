package irvine.oeis;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Triangular transforms using Gaussian binomial coefficients.
 * @author Gregory Morse
 */
public final class GaussianBinomialTransforms {

  private GaussianBinomialTransforms() {
  }

  /**
   * Generalized q-Stirling numbers obtained by binomial differences.
   * @param n row
   * @param k column
   * @param q integer base greater than one
   * @return the entry
   */
  public static Z stirling(final int n, final int k, final int q) {
    Z total = Z.ZERO;
    for (int j = 0; j <= k; ++j) {
      final Z value = Binomial.binomial((long) n + k, k - j).multiply(Binomial.gaussianBinomial((long) n + j, j, q));
      total = total.signedAdd(((k - j) & 1) == 0, value);
    }
    return total.divide(Z.valueOf(q - 1).pow(k));
  }

  /**
   * Multiply the shifted Gaussian Pascal inverse by a shifted column,
   * using q=2.
   * @param n row
   * @param k column
   * @return the entry
   */
  public static Z inverseProduct(final int n, final int k) {
    if (k == n) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.ZERO;
    }
    final int r = n - k;
    Z total = Z.ZERO;
    for (int j = 0; j < r; ++j) {
      final Z entry = Binomial.gaussianBinomial(r - 1, j, 2)
        .multiply(Binomial.gaussianBinomial(n - 1L + j, n - 2, 2))
        .shiftLeft((long) (r - j - 1) * (r - j - 2) / 2);
      total = total.signedAdd(((r - j - 1) & 1) == 0, entry);
    }
    return total;
  }
}

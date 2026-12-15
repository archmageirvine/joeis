package irvine.oeis.triangle;

import java.util.function.BiFunction;

import irvine.math.z.Z;

/**
 * Coefficients in descending order of the fusion of two polynomial sequences.
 * @author Gregory Morse
 */
public class PolynomialFusion extends Triangle {

  private final BiFunction<Integer, Integer, Z> mP;
  private final BiFunction<Integer, Integer, Z> mQ;

  /**
   * Construct a fusion.
   * @param p coefficient of x^k in P(n,x)
   * @param q coefficient of x^k in Q(n,x)
   */
  protected PolynomialFusion(final BiFunction<Integer, Integer, Z> p, final BiFunction<Integer, Integer, Z> q) {
    mP = p;
    mQ = q;
  }

  /**
   * Construct a self-fusion.
   * @param p coefficient of x^k in P(n,x)
   */
  protected PolynomialFusion(final BiFunction<Integer, Integer, Z> p) {
    this(p, p);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    // Only Q(n-j,x) of degree at least n-k can contribute.
    Z sum = Z.ZERO;
    for (int j = 0; j <= k && j < n; ++j) {
      sum = sum.add(mP.apply(n - 1, j).multiply(mQ.apply(n - j, n - k)));
    }
    return sum;
  }
}

package irvine.oeis.triangle;

import java.util.function.BiFunction;

import irvine.math.z.Z;

/**
 * Coefficients in descending order of the fission of two polynomial sequences.
 * @author Gregory Morse
 */
public class PolynomialFission extends Triangle {

  private final BiFunction<Integer, Integer, Z> mP;
  private final BiFunction<Integer, Integer, Z> mQ;

  /**
   * Construct the fission.
   * @param p coefficient of x^k in P(n,x)
   * @param q coefficient of x^k in Q(n,x)
   */
  protected PolynomialFission(final BiFunction<Integer, Integer, Z> p, final BiFunction<Integer, Integer, Z> q) {
    mP = p;
    mQ = q;
  }

  /**
   * Construct a self-fission.
   * @param p coefficient of x^k in P(n,x)
   */
  protected PolynomialFission(final BiFunction<Integer, Integer, Z> p) {
    this(p, p);
  }

  @Override
  protected Z compute(final int n, final int k) {
    Z sum = Z.ZERO;
    // Q(n-j,x) must have degree at least n-k to contribute.
    for (int j = 0; j <= k; ++j) {
      sum = sum.add(mP.apply(n + 1, j).multiply(mQ.apply(n - j, n - k)));
    }
    return sum;
  }
}

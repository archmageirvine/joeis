package irvine.oeis.a218;

import irvine.math.polynomial.BernoulliCoefficient;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A218853 Triangle read by rows, coefficients of the Bernoulli polynomials B_{n}(x) times A144845(n) in increasing powers.
 * @author Gregory Morse
 */
public class A218853 extends Triangle {

  private Z mDenominator = Z.ONE;

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      mDenominator = BernoulliCoefficient.denominator(n);
    }
    return BernoulliCoefficient.coefficient(n, k).multiply(mDenominator).toZ();
  }
}

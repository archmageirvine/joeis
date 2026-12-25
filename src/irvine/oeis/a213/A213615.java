package irvine.oeis.a213;

import irvine.math.polynomial.BernoulliCoefficient;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A213615 Triangle read by rows, coefficients of the Bernoulli polynomials B_{n}(x) times A144845(n) in descending order of powers.
 * @author Gregory Morse
 */
public class A213615 extends Triangle {

  private Z mDenominator = Z.ONE;

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      mDenominator = BernoulliCoefficient.denominator(n);
    }
    return BernoulliCoefficient.coefficient(n, n - k).multiply(mDenominator).toZ();
  }
}

package irvine.oeis.a137;

import irvine.math.function.Functions;
import irvine.math.polynomial.BernoulliCoefficient;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A137777 Triangular sequence of coefficients from the expansion of the derivative of the Bernoulli polynomial function: p(x,t) = t*exp(x*t)/(exp(t)-1); q(x,t) = p'(x,t) = dp(x,t)/dt.
 * @author Gregory Morse
 */
public class A137777 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return BernoulliCoefficient.coefficient(n, k).multiply(Functions.FACTORIAL.z(n + 1)).multiply(2).toZ();
  }
}

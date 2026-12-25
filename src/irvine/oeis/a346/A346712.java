package irvine.oeis.a346;

import irvine.math.polynomial.BernoulliCoefficient;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A346712 Denominators of a fractional order v differentiation of the Bernoulli polynomials with v = 1/2, evaluated at x = 1 and normalized by sqrt(Pi).
 * @author Gregory Morse
 */
public class A346712 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    return BernoulliCoefficient.halfDerivative(++mN, false).den();
  }
}

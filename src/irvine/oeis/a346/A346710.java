package irvine.oeis.a346;

import irvine.math.polynomial.BernoulliCoefficient;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A346710 The denominators of the semiderivative of the Bernoulli polynomials at x = 1 and normalized by sqrt(Pi).
 * @author Gregory Morse
 */
public class A346710 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    return BernoulliCoefficient.halfDerivative(++mN, true).den();
  }
}

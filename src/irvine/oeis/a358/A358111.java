package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.polynomial.BernoulliCoefficient;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A358111 The multiplicative inverse of the coefficients of the factorially normalized Bernoulli polynomials (provided they do not vanish, otherwise by convention 0).
 * @author Gregory Morse
 */
public class A358111 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    final Q c = BernoulliCoefficient.coefficient(n, k);
    return c.isZero() ? Z.ZERO : new Q(Functions.FACTORIAL.z(n)).divide(c).toZ();
  }
}

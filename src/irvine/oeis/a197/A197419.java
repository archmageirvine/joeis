package irvine.oeis.a197;

import irvine.math.polynomial.BernoulliTransforms;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A197419 Triangle with the numerator of the coefficient [x^k] of the second order Bernoulli polynomial B_n^(2)(x) in row n, column 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A197419 extends Triangle {

  private final BernoulliTransforms mTable = new BernoulliTransforms(1);

  @Override
  protected Z compute(final int n, final int k) {
    return mTable.generalized(n - k, 2).multiply(Binomial.binomial(n, k)).num();
  }
}

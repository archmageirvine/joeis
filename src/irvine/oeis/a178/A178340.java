package irvine.oeis.a178;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A178340 Triangle T(n,m) read by rows: denominator of the coefficient [x^m] of the umbral inverse Bernoulli polynomial B^{-1}(n,x).
 * @author Gregory Morse
 */
public class A178340 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return new Q(Binomial.binomial(n + 1, k), n + 1).den();
  }
}

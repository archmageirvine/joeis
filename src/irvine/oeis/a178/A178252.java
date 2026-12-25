package irvine.oeis.a178;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A178252 Triangle T(n,m) read by rows: the numerator of the coefficient [x^m] of the umbral inverse Bernoulli polynomials B^{-1}(n,x), 0 &lt;= m &lt;= n.
 * @author Gregory Morse
 */
public class A178252 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return new Q(Binomial.binomial(n + 1, k), n + 1).num();
  }
}

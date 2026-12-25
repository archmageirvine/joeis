package irvine.oeis.a178;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A178395 Triangle T(n,m) read by rows: the numerator of the coefficient [x^m] of the inverse Euler polynomial E^{-1}(n,x), 0 &lt;= m &lt;= n.
 * @author Gregory Morse
 */
public class A178395 extends Triangle {
  @Override
  protected Z compute(final int n, final int k) {
    return new Q(Binomial.binomial(n, k).add(n == k ? 1 : 0), Z.TWO).num();
  }
}

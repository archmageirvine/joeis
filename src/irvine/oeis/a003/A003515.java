package irvine.oeis.a003;

import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;

/**
 * A003515 Number of series-reduced connected labeled graphs with n nodes.
 * @author Sean A. Irvine
 */
public class A003515 extends A003514 {

  @Override
  protected Polynomial<Q> egf(final int n) {
    final SeriesRing<Q> ring = SeriesRing.SQ;
    final Series<Q> f = ring.create(super.egf(n));
    return ring.toPolynomial(ring.integrate(ring.divide(ring.diff(f), f)), n);
  }
}

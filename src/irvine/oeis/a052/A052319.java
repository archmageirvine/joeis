package irvine.oeis.a052;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.a006.A006882;
import irvine.oeis.gf.EgfSequence;

/**
 * A052319 Number of increasing rooted trimmed trees with n nodes.
 * @author Sean A. Irvine
 */
public class A052319 extends EgfSequence {

  /** Construct the sequence. */
  public A052319() {
    super(1, SQ.integrate(SQ.divide(SQ.one(), SQ.substitute(SQ.integrate(Series.createEgf(new A006882()), Q.ONE), SQ.negate(SQ.x())))));
  }
}

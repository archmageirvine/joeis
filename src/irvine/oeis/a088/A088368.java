package irvine.oeis.a088;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A088368 G.f. satisfies: A(x) = Sum_{n&gt;=0} n!*x^n*A(x)^n.
 * @author Sean A. Irvine
 */
public class A088368 extends GfSequence {

  /** Construct the sequence. */
  public A088368() {
    super(0, SQ.shift(SQ.reversion(SQ.divide(SQ.x(), new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        return Q.valueOf(Functions.FACTORIAL.z(n));
      }
    })), -1));
  }
}

package irvine.oeis.a074;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.oeis.gf.EgfSequence;

/**
 * A074708 -log(1-Sum_{n&gt;0} x^n/n^2) = Sum_{n&gt;=0} a(n)*x^n/n!^2.
 * @author Sean A. Irvine
 */
public class A074708 extends EgfSequence {

  /** Construct the sequence. */
  public A074708() {
    super(1, SQ.negate(RationalSeriesEnum.LOG1P.s(SQ.negate(SQ.integrate(SQ.shift(SQ.negate(RationalSeriesEnum.LOG1P.s(SQ.negate(SQ.x()))), -1))))));
  }

  @Override
  protected Q q(final long n) {
    return super.q(n).multiply(Functions.FACTORIAL.z(n));
  }
}

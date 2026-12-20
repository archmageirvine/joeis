package irvine.oeis.a074;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.oeis.gf.EgfSequence;

/**
 * A074706 1/(1+Sum_{n&gt;0} (-x)^n/n^2) = Sum_{n&gt;=0} a(n)*x^n/n!^2.
 * @author Sean A. Irvine
 */
public class A074706 extends EgfSequence {

  /** Construct the sequence. */
  public A074706() {
    super(0, SQ.divide(SQ.one(), SQ.add(SQ.one(), SQ.integrate(SQ.shift(SQ.negate(RationalSeriesEnum.LOG1P.s(SQ.x())), -1)))));
  }

  @Override
  protected Q q(final long n) {
    return super.q(n).multiply(Functions.FACTORIAL.z(n));
  }
}

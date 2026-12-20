package irvine.oeis.a062;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.oeis.gf.EgfSequence;

/**
 * A062995 Doubly exponentiate the Bessel function I(0,2*sqrt(z)).
 * @author Sean A. Irvine
 */
public class A062995 extends EgfSequence {

  /** Construct the sequence. */
  public A062995() {
    super(0, RationalSeriesEnum.EXP.s(SQ.subtract(RationalSeriesEnum.EXP.s(SQ.subtract(SQ.hadamardMultiply(RationalSeriesEnum.EXP.s(), RationalSeriesEnum.EXP.s()), SQ.one())), SQ.one())));
  }

  @Override
  protected Q q(final long n) {
    return super.q(n).multiply(Functions.FACTORIAL.z(n));
  }
}

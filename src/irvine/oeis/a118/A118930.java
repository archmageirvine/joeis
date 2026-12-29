package irvine.oeis.a118;

import irvine.math.predicate.Predicates;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.z.Z;
import irvine.oeis.gf.EgfSequence;

/**
 * A118930 E.g.f.: A(x) = exp( Sum_{n&gt;=0} x^(2^n)/2^(2^n-1) ).
 * @author Sean A. Irvine
 */
public class A118930 extends EgfSequence {

  /** Construct the sequence. */
  public A118930() {
    super(0, RationalSeriesEnum.EXP.s(new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        return Predicates.POWER_OF_TWO.is(n) ? new Q(Z.ONE, Z.ONE.shiftLeft(n - 1)) : Q.ZERO;
      }
    }));
  }
}


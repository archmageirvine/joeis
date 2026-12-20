package irvine.oeis.a061;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A061401 From solution to a Picard-Fuchs equation.
 * @author Sean A. Irvine
 */
public class A061401 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> f = new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long k) {
        if (k == 0) {
          return Q.ZERO;
        }
        final Q t = new Q(Functions.FACTORIAL.z(3 * k), Functions.FACTORIAL.z(k).pow(3).multiply(k));
        return (k & 1) == 1 ? t : t.negate();
      }
    };
    return SQ.reversion(SQ.divide(SQ.x(), RationalSeriesEnum.EXP.s(f)));
  }

  /** Construct the sequence. */
  public A061401() {
    super(1, gf());
  }
}

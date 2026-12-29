package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000111;
import irvine.oeis.gf.GfSequence;

/**
 * A115455 a(n) = number of reverse alternating fixed-point-free involutions w on 1,2,...,2n, i.e., w(1) &lt; w(2) &gt; w(3) &lt; w(4) &gt; ... &lt; w(2n), w^2=1 and w(i) != i for all i.
 * @author Sean A. Irvine
 */
public class A115455 extends GfSequence {

  private static final DirectSequence E = DirectSequence.create(new A000111());
  private static Series<Q> build() {
    final Series<Q> v = SQ.divide(RationalSeriesEnum.LOG1P.s(SQ.subtract(SQ.divide(SQ.onePlusXToTheN(1), SQ.oneMinusXToTheN(1)), SQ.one())), Q.FOUR);
    final Series<Q> d = SQ.inverse(SQ.multiply(SQ.powE(SQ.oneMinusXToTheN(2), Q.ONE_QUARTER), SQ.sqrt(SQ.onePlusXToTheN(1))));
    final Series<Q> sum = new AbstractInfiniteSeries<Q>() {
      private Series<Q> mS = SQ.zero();
      private long mK = 0;
      @Override
      public Q coeff(final long n) {
        while (n >= mK) {
          mS = SQ.add(mS, SQ.multiply(SQ.pow(v, mK), new Q(E.a(2 * mK), Functions.FACTORIAL.z(mK))));
          ++mK;
        }
        return mS.coeff(n);
      }
    };
    return SQ.multiply(sum, d);
  }

  /** Construct the sequence. */
  public A115455() {
    super(0, build());
  }
}


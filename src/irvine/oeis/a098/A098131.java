package irvine.oeis.a098;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.GfSequence;

/**
 * A098131 G.f.: Sum_{k>=0} x^(k^2)/(1-x)^k
 * @author Sean A. Irvine
 */
public class A098131 extends GfSequence {

  private static final String TERM = "x^(k^2)/(1-x)^k";

  /** Construct the sequence. */
  public A098131() {
    super(0, new AbstractInfiniteSeries<>() {
      private Series<Q> mSum = SQ.zero();
      private long mK = 0;

      @Override
      public Q coeff(final long n) {
        while (n >= mK * mK) {
          final Series<Q> t = SeriesParser.parse(TERM.replace("k", String.valueOf(mK)));
          //final Series<Q> t = SQ.divide(SQ.monomial(mK * mK), SQ.pow(SQ.oneMinusXToTheN(1), mK));
          mSum = SQ.add(mSum, t);
          ++mK;
        }
        return mSum.coeff(n);
      }
    });
  }
}


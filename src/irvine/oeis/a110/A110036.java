package irvine.oeis.a110;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.GfSequence;

/**
 * A110036 Constant terms of the partial quotients of the continued fraction expansion of 1 + Sum_{n&gt;=0} 1/x^(2^n), where each partial quotient has the form {x + a(n)} after the initial constant term of 1.
 * @author Sean A. Irvine
 */
public class A110036 extends GfSequence {

  /** Construct the sequence. */
  public A110036() {
    super(0, SQ.subtract(SeriesParser.parse("(1-x+3*x^2+x^3)/(1+x^2)"), SQ.multiply(new AbstractInfiniteSeries<>() {
      private Series<Q> mS = SQ.zero();
      private long mK = 1;
      @Override
      public Q coeff(final long n) {
        while (n >= 3L << (mK - 1)) {
          final Series<Q> p = SQ.product(0, mK, j -> SQ.onePlusXToTheN(1L << j));
          mS = SQ.add(mS, SQ.shift(SQ.inverse(p), 3L << (mK - 1)));
          ++mK;
        }
        return mS.coeff(n);
      }
    }, Q.TWO)));
  }
}

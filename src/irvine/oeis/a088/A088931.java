package irvine.oeis.a088;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A088931 G.f.: Sum_{n &gt;= 1} ( x^(2^n)/ ((1+x^(2^(n-1)))*Product_{j=0..n-1} (1-x^(2^j)) ) ).
 * @author Sean A. Irvine
 */
public class A088931 extends GfSequence {

  /** Construct the sequence. */
  public A088931() {
    super(0, new AbstractInfiniteSeries<>() {
      private Series<Q> mSum = SQ.zero();
      private long mK = 1;

      @Override
      public Q coeff(final long n) {
        while (n >= 1L << mK) {
          final Series<Q> s = SQ.onePlusXToTheN(1L << (mK - 1));
          final Series<Q> p = SQ.product(0, mK - 1, j -> SQ.oneMinusXToTheN(1L << j));
          mSum = SQ.add(mSum, SQ.shift(SQ.inverse(SQ.multiply(s, p)), 1L << mK));
          ++mK;
        }
        return mSum.coeff(n);
      }
    });
  }
}

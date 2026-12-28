package irvine.oeis.a115;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A115029 Number of partitions of n such that all parts, with the possible exception of the smallest, appear only once.
 * @author Sean A. Irvine
 */
public class A115029 extends GfSequence {

  /** Construct the sequence. */
  public A115029() {
    super(0, new AbstractInfiniteSeries<>() {
      private Series<Q> mS = SQ.one();
      private long mK = 1;

      @Override
      public Q coeff(final long n) {
        while (n >= mK) {
          final Series<Q> t = Series.createProduct("1+x^k", mK + 1);
          mS = SQ.add(mS, SQ.shift(SQ.divide(t, SQ.oneMinusXToTheN(mK)), mK));
          ++mK;
        }
        return mS.coeff(n);
      }
    });
  }
}


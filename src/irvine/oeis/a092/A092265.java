package irvine.oeis.a092;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A092265 Sum of smallest parts of all partitions of n into distinct parts.
 * @author Sean A. Irvine
 */
public class A092265 extends GfSequence {

  /** Construct the sequence. */
  public A092265() {
    super(1, new AbstractInfiniteSeries<>() {
      private Series<Q> mSum = SQ.zero();
      private long mK = 1;
      @Override
      public Q coeff(final long n) {
        while (n >= mK) {
          mSum = SQ.add(mSum, SQ.shift(SQ.multiply(Series.createProduct("1+x^k", mK + 1), Q.valueOf(mK)), mK));
          ++mK;
        }
        return mSum.coeff(n);
      }
    });
  }
}

package irvine.oeis.a097;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A097986 Number of strict integer partitions of n with a part dividing all the other parts.
 * @author Sean A. Irvine
 */
public class A097986 extends GfSequence {

  /** Construct the sequence. */
  public A097986() {
    super(1, new AbstractInfiniteSeries<>() {
      private Series<Q> mS = SQ.zero();
      private long mK = 1;

      @Override
      public Q coeff(final long n) {
        while (n >= mK) {
          mS = SQ.add(mS, SQ.shift(Series.createProduct("1 + x^(k*" + mK + ")", 2), mK));
          ++mK;
        }
        return mS.coeff(n);
      }
    });
  }
}

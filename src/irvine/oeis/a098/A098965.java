package irvine.oeis.a098;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A098965 Number of integer partitions of n into distinct parts &gt; 1 with a part dividing all the other parts.
 * @author Sean A. Irvine
 */
public class A098965 extends GfSequence {

  /** Construct the sequence. */
  public A098965() {
    super(1, new AbstractInfiniteSeries<>() {
      private Series<Q> mS = SQ.zero();
      private long mK = 2;
      @Override
      public Q coeff(final long n) {
        while (n >= mK) {
          mS = SQ.add(mS, SQ.shift(Series.createProduct("1 + x^(" + mK + "*k)", 2), mK));
          ++mK;
        }
        return mS.coeff(n);
      }
    });
  }
}

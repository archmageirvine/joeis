package irvine.oeis.a096;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A096403 Number of partitions of n in which number of least parts is equal to least part.
 * @author Sean A. Irvine
 */
public class A096403 extends GfSequence {

  /** Construct the sequence. */
  public A096403() {
    super(1, new AbstractInfiniteSeries<>() {
      private Series<Q> mS = SQ.zero();
      private long mK = 1;

      @Override
      public Q coeff(final long n) {
        while (n >= mK * mK) {
          mS = SQ.add(mS, SQ.shift(SQ.inverse(Series.createProduct("1-x^k", mK + 1)), mK * mK));
          ++mK;
        }
        return mS.coeff(n);
      }
    });
  }
}

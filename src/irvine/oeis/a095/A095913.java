package irvine.oeis.a095;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A095913 Number of plasma partitions of 2n-1.
 * @author Sean A. Irvine
 */
public class A095913 extends GfSequence {

  /** Construct the sequence. */
  public A095913() {
    super(1, new AbstractInfiniteSeries<>() {
      private Series<Q> mS = SQ.zero();
      private long mK = 1;

      @Override
      public Q coeff(final long n) {
        while (n >= mK + 2) {
          mS = SQ.add(mS, SQ.shift(SQ.inverse(SQ.product(1, mK, j -> SQ.oneMinusXToTheN(2 * j - 1))), mK + 2));
          ++mK;
        }
        return mS.coeff(n);
      }
    });
  }
}

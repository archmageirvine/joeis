package irvine.oeis.a089;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A089299 Number of square plane partitions of n.
 * @author Sean A. Irvine
 */
public class A089299 extends GfSequence {

  /** Construct the sequence. */
  public A089299() {
    super(0, new AbstractInfiniteSeries<>() {
      private Series<Q> mSum = SQ.zero();
      private long mK = 0;

      @Override
      public Q coeff(final long n) {
        while (n >= mK * mK) {
          final Series<Q> prod = SQ.product(1, 2 * mK - 1, j -> SQ.pow(SQ.oneMinusXToTheN(j), Math.min(j, 2 * mK - j)));
          mSum = SQ.add(mSum, SQ.shift(SQ.inverse(prod), mK * mK));
          ++mK;
        }
        return mSum.coeff(n);
      }
    });
  }
}

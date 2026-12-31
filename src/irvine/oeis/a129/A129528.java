package irvine.oeis.a129;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A129528 Number of Dyck paths such that the sum of the peak-abscissae is n.
 * @author Sean A. Irvine
 */
public class A129528 extends GfSequence {

  private static Series<Q> prod(final long n) {
    return SQ.product(2, n, k -> SQ.divide(SQ.oneMinusXToTheN(n + k), SQ.oneMinusXToTheN(k)));
  }

  /** Construct the sequence. */
  public A129528() {
    super(0, new AbstractInfiniteSeries<>() {
      private Series<Q> mSum = SQ.zero();
      private long mK = 0;
      @Override
      public Q coeff(final long n) {
        while (n >= mK) {
          mSum = SQ.add(mSum, SQ.shift(prod(mK), mK));
          ++mK;
        }
        return mSum.coeff(n);
      }
    });
  }
}

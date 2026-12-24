package irvine.oeis.a096;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A096401 Number of balanced partitions of n into distinct parts: least part is equal to number of parts.
 * @author Sean A. Irvine
 */
public class A096401 extends GfSequence {

  /** Construct the sequence. */
  public A096401() {
    super(1, new AbstractInfiniteSeries<>() {
      private Series<Q> mS = SQ.zero();
      private Series<Q> mProd = SQ.one();
      private long mK = 1;
      @Override
      public Q coeff(final long n) {
        while (n >= (3 * mK - 1) * mK / 2) {
          mProd = SQ.multiply(mProd, SQ.oneMinusXToTheN(mK));
          final Series<Q> num = SQ.subtract(SQ.monomial((3 * mK - 1) * mK / 2), SQ.monomial((3 * mK + 1) * mK / 2));
          mS = SQ.add(mS, SQ.divide(num, mProd));
          ++mK;
        }
        return mS.coeff(n);
      }
    });
  }
}

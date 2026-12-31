package irvine.oeis.a128;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A128742 Number of compositions of n which avoid the pattern 112.
 * @author Sean A. Irvine
 */
public class A128742 extends GfSequence {

  /** Construct the sequence. */
  public A128742() {
    super(0, SQ.inverse(SQ.subtract(SQ.one(), new AbstractInfiniteSeries<>() {
      private Series<Q> mS = SQ.zero();
      private long mK = 1;
      @Override
      public Q coeff(final long n) {
        while (n >= mK) {
          final Series<Q> prod = SQ.product(1, mK - 1, j -> SQ.oneMinusXToTheN(2 * j));
          mS = SQ.add(mS, SQ.shift(prod, mK));
          ++mK;
        }
        return mS.coeff(n);
      }
    })));
  }
}

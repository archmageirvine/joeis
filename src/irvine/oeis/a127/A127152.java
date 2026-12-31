package irvine.oeis.a127;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A127152 Sum of the Strahler numbers of all full binary trees with n internal vertices.
 * @author Sean A. Irvine
 */
public class A127152 extends GfSequence {

  /** Construct the sequence. */
  public A127152() {
    super(0, new AbstractInfiniteSeries<>() {
      private Series<Q> mF = SQ.one();
      private Series<Q> mS = SQ.one();
      private long mK = 1;

      @Override
      public Q coeff(final long n) {
        while (n >= mK) {
          mF = SQ.add(SQ.shift(SQ.square(mF), 1), SQ.multiply(mS, SQ.shift(SQ.multiply(mF, Q.TWO), 1)));
          mS = SQ.add(mS, mF);
          ++mK;
        }
        return mF.coeff(n);
      }
    });
  }
}

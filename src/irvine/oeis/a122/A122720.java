package irvine.oeis.a122;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.gf.GfSequence;

/**
 * A122720 Number of free generators of degree n of the primitive Lie algebra of the Hopf algebra of parking functions.
 * @author Sean A. Irvine
 */
public class A122720 extends GfSequence {

  private static Series<Q> build() {
    final Sequence c = new A122708();
    final Series<Q> prod = new AbstractInfiniteSeries<>() {
      private Series<Q> mProd = SQ.one();
      private long mK = 1;
      @Override
      public Q coeff(final long n) {
        while (n >= mK) {
          mProd = SQ.multiply(mProd, SQ.powE(SQ.oneMinusXToTheN(mK), Q.valueOf(c.next())));
          ++mK;
        }
        return mProd.coeff(n);
      }
    };
    return SQ.subtract(SQ.one(), prod);
  }

  /** Construct the sequence. */
  public A122720() {
    super(1, build());
  }
}


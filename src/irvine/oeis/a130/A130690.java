package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A130690 Number of partitions of n such that the largest part is coprime to every other part.
 * @author Sean A. Irvine
 */
public class A130690 extends GfSequence {

  private static Series<Q> product(final long k) {
    return new AbstractInfiniteSeries<>() {
      private Series<Q> mProd = SQ.one();
      private long mD = 1;
      @Override
      public Q coeff(final long n) {
        while (n >= mD && n <= k) {
          if (Functions.GCD.l(k, mD) == 1) {
            mProd = SQ.multiply(mProd, SQ.oneMinusXToTheN(mD));
          }
          ++mD;
        }
        return mProd.coeff(n);
      }
    };
  }

  /** Construct the sequence. */
  public A130690() {
    super(0, new AbstractInfiniteSeries<>() {
      private Series<Q> mS = SQ.zero();
      private long mK = 0;
      @Override
      public Q coeff(final long n) {
        while (n >= mK) {
          mS = SQ.add(mS, SQ.shift(SQ.inverse(product(mK)), mK));
          ++mK;
        }
        return mS.coeff(n);
      }
    });
  }
}

package irvine.oeis.a130;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A130708 Number of compositions of n such that every part divides the largest part.
 * @author Sean A. Irvine
 */
public class A130708 extends GfSequence {

  private static Series<Q> product(final long k) {
    return SQ.multiply(
      new AbstractInfiniteSeries<>() {
        @Override
        public Q coeff(final long n) {
          if (n == 0) {
            return Q.ONE;
          }
          return k % n == 0 ? Q.NEG_ONE : Q.ZERO;
        }

        @Override
        public long bound() {
          return k;
        }
      },
      new AbstractInfiniteSeries<>() {
        @Override
        public Q coeff(final long n) {
          if (n == 0) {
            return Q.ONE;
          }
          if (n >= k) {
            return Q.ZERO;
          }
          return k % n == 0 ? Q.NEG_ONE : Q.ZERO;
        }

        @Override
        public long bound() {
          return k - 1;
        }
      }
    );
  }

  /** Construct the sequence. */
  public A130708() {
    super(0, new AbstractInfiniteSeries<>() {
      private Series<Q> mS = SQ.one();
      private long mK = 1;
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

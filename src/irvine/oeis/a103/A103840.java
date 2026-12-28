package irvine.oeis.a103;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.GfSequence;

/**
 * A103840 Number of ways to represent n as a sum of b^e with b &gt;= 2, e &gt;= 2, e distinct.
 * @author Sean A. Irvine
 */
public class A103840 extends GfSequence {

  private static Series<Q> sum(final long e) {
    return new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        if (n == 0) {
          return Q.ONE;
        }
        final Z r = Z.valueOf(n).root(e);
        return r.compareTo(Z.ONE) > 0 && r.auxiliary() == 1 ? Q.ONE : Q.ZERO;
      }
    };
  }

  /** Construct the sequence. */
  public A103840() {
    super(0, new AbstractInfiniteSeries<>() {
      private Series<Q> mProd = SQ.one();
      private long mK = 2;
      @Override
      public Q coeff(final long n) {
        if (n == 0) {
          return Q.ONE;
        }
        while (n >= mK) {
          final Series<Q> s = sum(mK);
          mProd = SQ.multiply(mProd, s);
          ++mK;
        }
        return mProd.coeff(n);
      }
    });
  }
}

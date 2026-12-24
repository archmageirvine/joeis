package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A096161 Row sums for triangle A096162.
 * @author Sean A. Irvine
 */
public class A096161 extends GfSequence {

  private static Series<Q> sum(final long k) {
    return new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        return n % k == 0 ? new Q(Functions.FACTORIAL.z(n / k)) : Q.ZERO;
      }
    };
  }

  /** Construct the sequence. */
  public A096161() {
    super(1, new AbstractInfiniteSeries<>() {
      private Series<Q> mProd = SQ.one();
      private long mK = 1;

      @Override
      public Q coeff(final long n) {
        while (n >= mK) {
          mProd = SQ.multiply(mProd, sum(mK));
          ++mK;
        }
        return mProd.coeff(n);
      }
    });
  }
}

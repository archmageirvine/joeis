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

  // Multiply by 1 + x^(2^e) + x^(3^e) + ... using only nonzero coefficients.
  private static Series<Q> multiply(final Series<Q> product, final long e) {
    return SQ.cache(new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        Q sum = product.coeff(n);
        for (long b = 2; ; ++b) {
          final Z power = Z.valueOf(b).pow(e);
          if (power.compareTo(Z.valueOf(n)) > 0) {
            return sum;
          }
          sum = sum.add(product.coeff(n - power.longValue()));
        }
      }
    });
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
        // The first nonconstant term for exponent k is x^(2^k).
        while (mK < Long.SIZE - 1 && (1L << mK) <= n) {
          mProd = multiply(mProd, mK++);
        }
        return mProd.coeff(n);
      }
    });
  }
}

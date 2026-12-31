package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.z.Binomial;
import irvine.oeis.gf.EgfSequence;

/**
 * A129482 E.g.f.: A(x) = Product_{n&gt;=0} [1 + Sum_{k&gt;=n+1} C(k-1,n)*x^k/k! ].
 * @author Sean A. Irvine
 */
public class A129482 extends EgfSequence {

  private static Series<Q> sum(final long k) {
    return new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        if (n == 0) {
          return Q.ONE;
        }
        return n > k ? new Q(Binomial.binomial(n - 1, k), Functions.FACTORIAL.z(n)) : Q.ZERO;
      }
    };
  }

  /** Construct the sequence. */
  public A129482() {
    super(0, new AbstractInfiniteSeries<>() {
      private Series<Q> mProd = SQ.one();
      private long mK = 0;
      @Override
      public Q coeff(final long n) {
        while (n >= mK) {
          mProd = SQ.multiply(mProd, sum(mK++));
        }
        return mProd.coeff(n);
      }
    });
  }
}

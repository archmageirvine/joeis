package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.EgfSequence;

/**
 * A129483 E.g.f.: A(x) = Product_{n&gt;=0} { exp(x)*[Sum_{k=0..n} (-x)^k/k! ] }.
 * @author Sean A. Irvine
 */
public class A129483 extends EgfSequence {

  private static Series<Q> sum(final long k) {
    return new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        return n > k ? Q.ZERO : new Q(Z.NEG_ONE.pow(n), Functions.FACTORIAL.z(n));
      }
    };
  }

  /** Construct the sequence. */
  public A129483() {
    super(0, new AbstractInfiniteSeries<>() {
      private Series<Q> mProd = SQ.one();
      private long mK = 0;
      @Override
      public Q coeff(final long n) {
        while (n >= mK) {
          mProd = SQ.multiply(mProd, SQ.multiply(RationalSeriesEnum.EXP.s(), sum(mK++)));
        }
        return mProd.coeff(n);
      }
    });
  }
}

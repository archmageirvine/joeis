package irvine.oeis.a091;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.ProxySeries;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A091865 G.f. satisfies A(x) = 1 + x*A(x)*A(x^2)*A(x^3)*...*A(x^n)*...
 * @author Sean A. Irvine
 */
public class A091865 extends GfSequence {

  private static final ProxySeries<Q> PROXY = Series.createProxy();

  /** Construct the sequence. */
  public A091865() {
    super(0, PROXY);
    final Series<Q> prod = new AbstractInfiniteSeries<>() {
      private Series<Q> mProd = SQ.one();
      private long mK = 1;
      @Override
      public Q coeff(final long n) {
        while (n >= mK) {
          mProd = SQ.multiply(mProd, SQ.substitute(PROXY, mK));
          ++mK;
        }
        return mProd.coeff(n);
      }
    };
    PROXY.set(SQ.add(SQ.one(), SQ.shift(prod, 1)));
  }
}

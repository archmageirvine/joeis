package irvine.oeis.a192;

import irvine.factor.factor.Jaguar;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A192769 G.f. satisfies: A(x) = exp( Sum_{n&gt;=} (x^n/n)*[Sum_{d|n} d*A(x)^d]^n ).
 * @author Gregory Morse
 */
public class A192769 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final LogDerivativeTransform mA = new LogDerivativeTransform(new LambdaSequence(1, this::derivative));
  private final Series<Z> mSeries = new AbstractInfiniteSeries<>() {
    @Override
    public Z coeff(final long n) {
      return mA.a(n);
    }
  };

  private Z derivative(final long n) {
    Z total = Z.ZERO;
    for (long k = 1; k <= n; ++k) {
      Series<Z> f = RING.zero();
      for (final Z d : Jaguar.factor(k).divisors()) {
        f = RING.add(f, RING.multiply(RING.pow(mSeries, d), d));
      }
      total = total.add(RING.pow(f, k).coeff(n - k).multiply(n).divide(k));
    }
    return total;
  }

  @Override
  public Z next() {
    return mA.next();
  }
}

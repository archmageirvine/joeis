package irvine.oeis.a338;

import java.util.function.BiFunction;

import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.ProxySeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A338632 G.f. A(x) satisfies: 1 = A(x) - x/(A(x) - 3*x/(A(x) - 5*x/(A(x) - 7*x/(A(x) - 9*x/(A(x) - ...))))), a continued fraction relation.
 * @author Gregory Morse
 */
public class A338632 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final BiFunction<Long, Series<Z>, Series<Z>> mWeight;
  private final ProxySeries<Z> mA = new ProxySeries<>();
  private long mN = -1;

  /**
   * Construct the continued fraction.
   * @param weight numerator at level k with the factor x removed
   */
  protected A338632(final BiFunction<Long, Series<Z>, Series<Z>> weight) {
    mWeight = weight;
    mA.set(RING.add(RING.one(), RING.shift(tail(1), 1)));
  }

  /** Construct the sequence. */
  public A338632() {
    this((k, s) -> RING.coerce(2 * k - 1));
  }

  // The next level is only needed one degree later.
  private Series<Z> tail(final long k) {
    return new AbstractInfiniteSeries<>() {
      private Series<Z> mValue;

      @Override
      public Z coeff(final long n) {
        if (n < 0) {
          return Z.ZERO;
        }
        if (mValue == null) {
          mValue = RING.divide(mWeight.apply(k, mA), RING.subtract(mA, RING.shift(tail(k + 1), 1)));
        }
        return mValue.coeff(n);
      }
    };
  }

  @Override
  public Z next() {
    return mA.coeff(++mN);
  }
}

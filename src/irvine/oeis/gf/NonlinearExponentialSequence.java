package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * Coefficients of B = exp(Sum_{k &gt;= 1} x^k*H_k(x,B)/k),
 * where each local series H_k uses only the available coefficients of B.
 * @author Gregory Morse
 */
public class NonlinearExponentialSequence extends AbstractSequence {
  /** Integer formal power series arithmetic. */
  protected static final SeriesRing<Z> SZ = SeriesRing.SZ;

  private final List<Z> mCoefficients = new ArrayList<>(List.of(Z.ONE));
  private final List<Series<Z>> mKernels = new ArrayList<>();
  private final LogDerivativeTransform mExponential;
  private final Series<Z> mB = new AbstractInfiniteSeries<>() {
    @Override
    public Z coeff(final long n) {
      return mCoefficients.get(Math.toIntExact(n));
    }
  };
  private int mN = -1;

  /**
   * Construct the unit-constant solution of the exponential equation.
   * @param offset sequence offset
   * @param kernel the series H_k given k and B
   */
  protected NonlinearExponentialSequence(final int offset, final BiFunction<Long, Series<Z>, Series<Z>> kernel) {
    super(offset);
    mExponential = new LogDerivativeTransform(new LambdaSequence(1, n -> {
      mKernels.add(SZ.cache(kernel.apply(n, mB)));
      // n*[x^n] log B(x) is a divisor-weighted sum only when H_k uses x^k.
      Q sum = Q.ZERO;
      for (int k = 1; k <= n; ++k) {
        final Z term = mKernels.get(k - 1).coeff(n - k);
        sum = sum.add(new Q(term.multiply(n), k));
      }
      if (!sum.isInteger()) {
        throw new ArithmeticException("Nonintegral logarithmic derivative coefficient");
      }
      return sum.num();
    }));
  }

  /**
   * Substitute x times a unit series into another series.
   * @param outer outer series
   * @param unit unit-constant part of the inner series
   * @return outer(x*unit(x))
   */
  protected static Series<Z> compose(final Series<Z> outer, final Series<Z> unit) {
    final List<Series<Z>> powers = new ArrayList<>(List.of(SZ.one()));
    return SZ.cache(new AbstractInfiniteSeries<>() {
      @Override
      public Z coeff(final long n) {
        while (powers.size() <= n) {
          powers.add(SZ.pow(unit, (long) powers.size()));
        }
        Z sum = outer.coeff(0).multiply(powers.get(0).coeff(n));
        for (int j = 1; j <= n; ++j) {
          sum = sum.add(outer.coeff(j).multiply(powers.get(j).coeff(n - j)));
        }
        return sum;
      }
    });
  }

  /**
   * Return the currently known coefficients of the unit series.
   * @return the unit series
   */
  protected Series<Z> unitSeries() {
    return mB;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Z value = mExponential.a(mN);
    mCoefficients.add(value);
    return value;
  }
}

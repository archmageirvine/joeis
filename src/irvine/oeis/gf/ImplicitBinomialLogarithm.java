package irvine.oeis.gf;

import java.util.HashMap;
import java.util.Map;
import java.util.function.LongBinaryOperator;
import java.util.function.LongUnaryOperator;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.ProxySeries;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.z.Binomial;

/**
 * Series A whose logarithm is a sum of binomial powers times
 * <code>x^(n+s*k) A^f(n,k) / n</code> for n positive and k from 0 to n.
 * @author Gregory Morse
 */
public class ImplicitBinomialLogarithm extends IntegerGfSequence {

  private static Series<Q> series(final LongUnaryOperator power, final int shift, final LongBinaryOperator exponent) {
    final ProxySeries<Q> a = new ProxySeries<>();
    final Series<Q> log = new AbstractInfiniteSeries<>() {
      private final Map<Long, Series<Q>> mPowers = new HashMap<>();

      @Override
      public Q coeff(final long degree) {
        Q sum = Q.ZERO;
        for (long n = 1; n <= degree; ++n) {
          Q row = Q.ZERO;
          for (long k = 0; k <= n && n + shift * k <= degree; ++k) {
            final Series<Q> p = mPowers.computeIfAbsent(exponent.applyAsLong(n, k), e -> SQ.pow(a, e));
            row = row.add(p.coeff(degree - n - shift * k).multiply(Binomial.binomial(n, k).pow(power.applyAsLong(n))));
          }
          sum = sum.add(row.divide(n));
        }
        return sum;
      }
    };
    return a.set(RationalSeriesEnum.EXP.s(log));
  }

  /**
   * Construct the sequence.
   * @param power exponent of the binomial coefficient in row n
   * @param shift multiplier of k in the degree
   * @param exponent power of the unknown series
   */
  protected ImplicitBinomialLogarithm(final LongUnaryOperator power, final int shift, final LongBinaryOperator exponent) {
    super(0, series(power, shift, exponent));
  }
}

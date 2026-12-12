package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.function.BiFunction;
import java.util.function.LongFunction;

import irvine.factor.factor.Jaguar;
import irvine.math.api.RationalSequence;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Extract the coefficients of the factors in a formal power product.
 * @author Gregory Morse
 */
public class InversePowerProduct extends Sequence1 implements RationalSequence {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final ArrayList<Q> mFactors = new ArrayList<>();
  private final LongFunction<Q> mLogDerivative;
  private final boolean mReciprocal;
  private final BiFunction<Integer, Q, Z> mOutput;

  /**
   * Construct the transform for a series with constant term one.
   * @param series input series
   * @param reciprocal true for factors 1/(1-a(n)x^n), false for factors 1+a(n)x^n
   * @param output integer representation of each rational factor
   */
  public InversePowerProduct(final Series<Q> series, final boolean reciprocal, final BiFunction<Integer, Q, Z> output) {
    this(derivative(series), reciprocal, output);
  }

  /**
   * Construct the transform with a given logarithmic derivative.
   * @param logDerivative coefficient function for x F'(x)/F(x), indexed from 1
   * @param reciprocal true for factors 1/(1-a(n)x^n)
   * @param output integer representation of each rational factor
   */
  public InversePowerProduct(final LongFunction<Q> logDerivative, final boolean reciprocal, final BiFunction<Integer, Q, Z> output) {
    mLogDerivative = logDerivative;
    mReciprocal = reciprocal;
    mOutput = output;
    mFactors.add(Q.ZERO);
  }

  private static LongFunction<Q> derivative(final Series<Q> series) {
    if (!Q.ONE.equals(series.coeff(0))) {
      throw new IllegalArgumentException("Expected a series with constant term 1");
    }
    final Series<Q> derivative = RING.divide(RING.diff(series), series);
    return n -> derivative.coeff(n - 1);
  }

  /**
   * Extract the even coefficients, replacing x^2 by x.
   * @param series original series
   * @return compressed series
   */
  public static Series<Q> even(final Series<Q> series) {
    return new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        return series.coeff(2 * n);
      }
    };
  }

  /**
   * Return the exact integer value of a rational factor.
   * @param a factor
   * @return integer value
   */
  protected static Z integer(final Q a) {
    if (!a.isInteger()) {
      throw new ArithmeticException("Expected an integral factor");
    }
    return a.num();
  }

  /**
   * Scale a factor of an exponential power product.
   * @param n factorial argument
   * @param a factor
   * @return scaled coefficient
   */
  protected static Z egf(final int n, final Q a) {
    return integer(a.multiply(Functions.FACTORIAL.z(n)));
  }

  @Override
  public Q nextQ() {
    final int n = mFactors.size();
    final Q log = mLogDerivative.apply(n);
    // For prod(1-c(d)*x^d)^r, [x^n] x*F'/F = -r * sum_{d|n} d*c(d)^(n/d).
    Q sum = mReciprocal ? log : log.negate();
    for (final Z divisor : Jaguar.factor(n).divisorsSorted()) {
      final int d = divisor.intValueExact();
      if (d == n) {
        break;
      }
      final Q c = mFactors.get(d);
      if (!c.isZero()) {
        sum = sum.subtract(c.pow(n / d).multiply(d));
      }
    }
    final Q factor = sum.divide(n);
    mFactors.add(factor);
    return mReciprocal ? factor : factor.negate();
  }

  @Override
  public Z next() {
    final int n = mFactors.size();
    return mOutput.apply(n, nextQ());
  }
}

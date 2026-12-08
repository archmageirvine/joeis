package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.IntFunction;
import java.util.function.IntToLongFunction;
import java.util.function.IntUnaryOperator;

import irvine.math.api.Ring;
import irvine.math.function.Functions;
import irvine.math.q.Rationals;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Coefficients of a unit series B(x) given by a product of factors
 * (1 + s*x^k*B(x^k)^p)^w, with parameters depending on k.
 * @author Gregory Morse
 */
public class ImplicitProductSequence extends AbstractSequence {

  /** One factor with parameters p, s, and k*w. */
  protected static final class Factor {
    private final int mPower;
    private final int mScale;
    private final long mWeight;

    /**
     * Construct a factor.
     * @param power exponent of the unknown series
     * @param scale coefficient of the degree-k term
     * @param weight outer exponent multiplied by k
     */
    public Factor(final int power, final int scale, final long weight) {
      mPower = power;
      mScale = scale;
      mWeight = weight;
    }
  }

  private static final class Series<E> {
    private final Ring<E> mRing;
    private final BiFunction<E, Integer, E> mDivide;
    private final List<E> mB = new ArrayList<>();
    private final List<E> mDerivative = new ArrayList<>();
    private final List<List<LocalFactor>> mFactors = new ArrayList<>();

    private final class LocalFactor {
      private final Factor mFactor;
      private final List<E> mPower = new ArrayList<>();
      private final List<E> mCoefficients = new ArrayList<>();
      private final List<E> mLogDerivative = new ArrayList<>();

      private LocalFactor(final Factor factor) {
        mFactor = factor;
        mPower.add(mRing.one());
        mCoefficients.add(mRing.one());
        mLogDerivative.add(mRing.zero());
      }

      private E advance(final int r) {
        if (mFactor.mPower == 1) {
          mCoefficients.add(scale(mB.get(r - 1), mFactor.mScale));
        } else {
          if (r > 1) {
            // x*(B^p)'*B = p*(B^p)*x*B'.
            final int q = r - 1;
            E c = mRing.zero();
            for (int j = 1; j <= q; ++j) {
              final long weight = (mFactor.mPower + 1L) * j - q;
              if (weight != 0) {
                c = mRing.add(c, scale(mRing.multiply(mB.get(j), mPower.get(q - j)), weight));
              }
            }
            mPower.add(mDivide.apply(c, q));
          }
          mCoefficients.add(scale(mPower.get(r - 1), mFactor.mScale));
        }
        // Compute the next coefficient of t*F'(t)/F(t).
        E log = scale(mCoefficients.get(r), r);
        for (int j = 1; j < r; ++j) {
          log = mRing.subtract(log, mRing.multiply(mCoefficients.get(j), mLogDerivative.get(r - j)));
        }
        mLogDerivative.add(log);
        return scale(log, mFactor.mWeight);
      }
    }

    private Series(final Ring<E> ring, final BiFunction<E, Integer, E> divide) {
      mRing = ring;
      mDivide = divide;
      mB.add(ring.one());
      mDerivative.add(ring.zero());
      mFactors.add(List.of());
    }

    private E scale(final E value, final long multiplier) {
      return mRing.multiply(value, mRing.coerce(multiplier));
    }

    private E coefficient(final int n, final IntFunction<Factor[]> factors) {
      if (n == 0) {
        return mRing.one();
      }
      final List<LocalFactor> newFactors = new ArrayList<>();
      for (final Factor factor : factors.apply(n)) {
        newFactors.add(new LocalFactor(factor));
      }
      mFactors.add(newFactors);
      E log = mRing.zero();
      for (int k = 1; k <= n; ++k) {
        if (n % k == 0) {
          for (final LocalFactor factor : mFactors.get(k)) {
            log = mRing.add(log, factor.advance(n / k));
          }
        }
      }
      mDerivative.add(log);
      // The product logarithmic derivative determines n*B_n.
      E total = log;
      for (int j = 1; j < n; ++j) {
        total = mRing.add(total, mRing.multiply(mDerivative.get(j), mB.get(n - j)));
      }
      final E coefficient = mDivide.apply(total, n);
      mB.add(coefficient);
      return coefficient;
    }
  }

  private final IntFunction<Z> mCoefficient;
  private int mN = -1;

  /**
   * Construct the sequence from the factors at each k.
   * @param offset sequence offset
   * @param exponential use factorial-scaled coefficients
   * @param factors factor parameters at each k
   */
  protected ImplicitProductSequence(final int offset, final boolean exponential, final IntFunction<Factor[]> factors) {
    super(offset);
    if (exponential) {
      final var series = new Series<>(Rationals.SINGLETON, (sum, n) -> sum.divide(n));
      mCoefficient = n -> {
        final var value = series.coefficient(n, factors).multiply(Functions.FACTORIAL.z(n + offset));
        if (!value.isInteger()) {
          throw new ArithmeticException("Nonintegral exponential coefficient");
        }
        return value.num();
      };
    } else {
      final var series = new Series<>(Integers.SINGLETON, (sum, n) -> {
        final Z[] qr = sum.divideAndRemainder(Z.valueOf(n));
        if (!qr[1].isZero()) {
          throw new ArithmeticException("Nonintegral series coefficient");
        }
        return qr[0];
      });
      mCoefficient = n -> series.coefficient(n, factors);
    }
  }

  /**
   * Construct the sequence with one factor at each k.
   * @param offset sequence offset
   * @param exponential use factorial-scaled coefficients
   * @param power exponent of the unknown series
   * @param scale coefficient of the degree-k term
   * @param weight outer exponent multiplied by k
   */
  protected ImplicitProductSequence(final int offset, final boolean exponential, final IntUnaryOperator power,
                                    final IntUnaryOperator scale, final IntToLongFunction weight) {
    this(offset, exponential, k -> new Factor[] {new Factor(power.applyAsInt(k), scale.applyAsInt(k), weight.applyAsLong(k))});
  }

  @Override
  public Z next() {
    return mCoefficient.apply(++mN);
  }
}

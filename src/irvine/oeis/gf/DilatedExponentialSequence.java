package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.LongFunction;

import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * Coefficients of B = exp(E) or B = 1 + x*exp(E), where
 * E = Sum_{k &gt;= 1} c(k)*x^(d*k)*H_k(x^k)/k and H_k is a
 * substitution into B^p, optionally multiplied by 1/(1-x).
 * @author Gregory Morse
 */
public class DilatedExponentialSequence extends AbstractSequence {

  /** Substitution in the local variable t of each summand. */
  protected enum Substitution {
    /** t. */
    IDENTITY,
    /** t for odd k and -t for even k. */
    EVEN_NEGATIVE,
    /** t+t^2. */
    QUADRATIC,
    /** t/(1-t). */
    GEOMETRIC,
    /** t/(1-t), with an additional factor of 1/(1-t). */
    GEOMETRIC_WITH_FACTOR
  }

  private final List<Z> mB = new ArrayList<>(List.of(Z.ONE));
  private final List<Z> mWeights = new ArrayList<>(List.of(Z.ZERO));
  private final List<Z> mSubstituted = new ArrayList<>(List.of(Z.ONE));
  private final Series<Z> mPower;
  private final LogDerivativeTransform mExponential;
  private final int mDegree;
  private final boolean mShifted;
  private final Substitution mSubstitution;
  private final LongFunction<Z> mWeight;
  private int mN = -1;

  /**
   * Construct the unit series.
   * @param offset sequence offset
   * @param degree leading degree d of each local summand
   * @param power power p of the unknown series
   * @param shifted use B = 1 + x*exp(E)
   * @param substitution substitution in the local variable
   * @param weight multiplier c(k)
   */
  protected DilatedExponentialSequence(final int offset, final int degree, final int power, final boolean shifted,
                                       final Substitution substitution, final LongFunction<Z> weight) {
    super(offset);
    if (degree < 1) {
      throw new IllegalArgumentException("The summand must have positive degree");
    }
    mDegree = degree;
    mShifted = shifted;
    mSubstitution = substitution;
    mWeight = weight;
    mPower = SeriesRing.SZ.pow(new AbstractInfiniteSeries<>() {
      @Override
      public Z coeff(final long n) {
        return mB.get(Math.toIntExact(n));
      }
    }, power);
    mExponential = new LogDerivativeTransform(new LambdaSequence(1, this::derivative));
  }

  private Z substitute(final int n) {
    Z total = Z.ZERO;
    for (int j = 0; j <= n; ++j) {
      final Z coefficient;
      switch (mSubstitution) {
        case QUADRATIC:
          coefficient = Binomial.binomial(j, n - j);
          break;
        case GEOMETRIC:
          coefficient = j == 0 ? Z.ZERO : Binomial.binomial(n - 1, j - 1);
          break;
        default:
          coefficient = Binomial.binomial(n, j);
          break;
      }
      if (!coefficient.isZero()) {
        total = total.add(mPower.coeff(j).multiply(coefficient));
      }
    }
    return total;
  }

  private Z coefficient(final int k, final int n) {
    if (mSubstitution == Substitution.IDENTITY) {
      return mPower.coeff(n);
    }
    if (mSubstitution == Substitution.EVEN_NEGATIVE) {
      final Z value = mPower.coeff(n);
      return ((k & 1) == 0 && (n & 1) != 0) ? value.negate() : value;
    }
    while (mSubstituted.size() <= n) {
      mSubstituted.add(substitute(mSubstituted.size()));
    }
    return mSubstituted.get(n);
  }

  private Z derivative(final long degree) {
    final int n = Math.toIntExact(degree);
    final int limit = n / mDegree;
    while (mWeights.size() <= limit) {
      mWeights.add(mWeight.apply(mWeights.size()));
    }
    // Applying x*d/dx to the kth summand cancels its denominator k.
    Z total = Z.ZERO;
    for (int k = 1; k <= limit; ++k) {
      if (n % k == 0) {
        final int r = n / k;
        total = total.add(coefficient(k, r - mDegree).multiply(mWeights.get(k)).multiply(r));
      }
    }
    return total;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Z value = mExponential.a(mShifted ? mN - 1 : mN);
    mB.add(value);
    return value;
  }
}

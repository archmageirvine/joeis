package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Coefficient-by-coefficient solution of an equation in a series A(x)=x+O(x^2)
 * and its composition iterates.
 * @author Gregory Morse
 */
public abstract class CompositionEquation extends AbstractSequence {

  protected static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private final List<Z[]> mPowers = new ArrayList<>();
  private final List<Z[]> mCompositions = new ArrayList<>();
  private final List<Z> mScales = new ArrayList<>();
  private final boolean mExponential;
  private final int mDilation;
  private final int mIterations;
  private int mAvailable;
  private final int mStep;
  private int mNextDegree;

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param degree first coefficient degree
   * @param step coefficient degree increment
   * @param iterations largest composition iterate used, or -1 to grow the table with degree
   * @param exponential whether to use factorial-scaled coefficients
   * @param dilation the additional scale applied as dilation^(degree-1)
   */
  protected CompositionEquation(final int offset, final int degree, final int step, final int iterations,
                                final boolean exponential, final int dilation) {
    super(offset);
    mNextDegree = degree;
    mStep = step;
    mIterations = iterations;
    mAvailable = iterations < 0 ? 1 : iterations;
    mExponential = exponential;
    mDilation = dilation;
    mPowers.add(new Z[] {Z.ONE});
    mPowers.add(new Z[] {Z.ZERO, Z.ONE});
    final Z[] zero = new Z[mAvailable + 1];
    final Z[] one = new Z[mAvailable + 1];
    for (int k = 0; k <= mAvailable; ++k) {
      zero[k] = Z.ZERO;
      one[k] = Z.ONE;
    }
    mCompositions.add(zero);
    mCompositions.add(one);
    mScales.add(Z.ONE);
    mScales.add(Z.ONE);
  }

  protected final Z coefficient(final int iterate, final int degree) {
    return degree < 0 ? Z.ZERO : mCompositions.get(degree)[iterate];
  }

  protected final Series<Q> iterate(final int order) {
    return new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        return n < 0 ? Q.ZERO : new Q(coefficient(order, Math.toIntExact(n)), mScales.get(Math.toIntExact(n)));
      }
    };
  }

  protected final Series<Q> eulerDerivative() {
    final Series<Q> series = iterate(1);
    return new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        return series.coeff(n).multiply(n);
      }
    };
  }

  /**
   * Obtain the scaled coefficient from the right-minus-left residual with the new term set to zero.
   * @param n degree
   * @param slope coefficient of the unknown term in left minus right
   * @param residual right minus left
   * @return the new scaled coefficient
   */
  protected final Z solve(final int n, final long slope, final Series<Q> residual) {
    final Q value = residual.coeff(n).multiply(mScales.get(n)).divide(slope);
    if (!value.isInteger()) {
      throw new ArithmeticException("Nonintegral coefficient at degree " + n);
    }
    return value.num();
  }

  protected abstract Z determine(int n);

  protected Z output(final int n) {
    return coefficient(1, n);
  }

  private void extendIterates(final int n) {
    if (mIterations < 0 && n > mAvailable) {
      final int k = ++mAvailable;
      for (int j = 0; j < n; ++j) {
        final Z[] row = Arrays.copyOf(mCompositions.get(j), k + 1);
        Z value = row[k - 1];
        if (j > 1) {
          value = value.add(row[1]);
          final Z[] powers = mPowers.get(j);
          for (int i = 2; i < j; ++i) {
            if (!powers[i].isZero()) {
              value = value.add(powers[i].multiply(coefficient(k - 1, i)));
            }
          }
        }
        row[k] = value;
        mCompositions.set(j, row);
      }
    }
  }

  private void append(final int n, final boolean required) {
    extendIterates(n);
    final Z scale = Z.valueOf(mDilation).pow(n - 1);
    mScales.add(mExponential ? scale.multiply(Functions.FACTORIAL.z(n)) : scale);
    final Z[] weighted = new Z[n];
    Z binomial = Z.ONE;
    for (int j = 1; j < n; ++j) {
      weighted[j] = coefficient(1, j).multiply(binomial);
      if (mExponential) {
        binomial = binomial.multiply(n - j).divide(j);
      }
    }
    // Ordinary powers, or exponential partial Bell polynomials.
    // At degree n, all columns except column 1 are independent of a(n).
    final Z[] powers = new Z[n + 1];
    powers[0] = Z.ZERO;
    powers[1] = Z.ZERO;
    powers[n] = Z.ONE;
    for (int k = 2; k < n; ++k) {
      Z s = mPowers.get(n - 1)[k - 1];
      for (int j = 2; j <= n - k + 1; ++j) {
        final Z value = mPowers.get(n - j)[k - 1];
        if (!weighted[j].isZero() && !value.isZero()) {
          s = s.add(weighted[j].multiply(value));
        }
      }
      powers[k] = s;
    }
    mPowers.add(powers);
    final Z[] compositions = new Z[mAvailable + 1];
    compositions[0] = Z.ZERO;
    compositions[1] = Z.ZERO;
    for (int k = 2; k <= mAvailable; ++k) {
      Z s = compositions[k - 1];
      for (int j = 2; j < n; ++j) {
        final Z value = coefficient(k - 1, j);
        if (!value.isZero() && !powers[j].isZero()) {
          s = s.add(value.multiply(powers[j]));
        }
      }
      compositions[k] = s;
    }
    mCompositions.add(compositions);
    final Z term = required ? determine(n) : Z.ZERO;
    powers[1] = term;
    for (int k = 1; k <= mAvailable; ++k) {
      compositions[k] = compositions[k].add(term.multiply(k));
    }
  }

  /**
   * Extend a consecutive coefficient sequence through the specified degree.
   * @param n required degree
   */
  protected final void ensureDegree(final int n) {
    while (mPowers.size() <= n) {
      append(mPowers.size(), true);
    }
  }

  @Override
  public Z next() {
    final int n = mNextDegree;
    mNextDegree += mStep;
    while (mPowers.size() <= n) {
      final int k = mPowers.size();
      append(k, k == n);
    }
    return output(n);
  }
}

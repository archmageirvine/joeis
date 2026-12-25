package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;

import irvine.math.polynomial.Polynomial;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Coefficients of an excursion generating function with polynomial step weights.
 * @author Gregory Morse
 */
public final class WeightedExcursionSeries extends AbstractInfiniteSeries<Z> {
  private final List<Z[]> mRows = new ArrayList<>();
  private final List<Step[]> mUp = new ArrayList<>();
  private final List<Step[]> mLevel = new ArrayList<>();
  private final IntFunction<Polynomial<Z>> mUpWeights;
  private final IntFunction<Polynomial<Z>> mLevelWeights;
  private final boolean mExponential;
  private long mAdvanceCost;

  /**
   * Construct excursions from and to height zero, with unweighted down steps.
   * @param up weights for a step from height h to h+1, indexed by h+1
   * @param level weights for a step from h to h, indexed by h
   * @param exponential use binomial rather than ordinary convolution
   */
  public WeightedExcursionSeries(final IntFunction<Polynomial<Z>> up, final IntFunction<Polynomial<Z>> level,
                                 final boolean exponential) {
    mUpWeights = up;
    mLevelWeights = level;
    mExponential = exponential;
  }

  private static final class Step {
    private final int mDegree;
    private final Z mWeight;

    private Step(final int degree, final Z weight) {
      mDegree = degree;
      mWeight = weight;
    }
  }

  private static Step[] steps(final Polynomial<Z> p) {
    if (!p.coeff(0).isZero()) {
      throw new IllegalArgumentException("Expected strictly positive up and level degrees");
    }
    final List<Step> result = new ArrayList<>();
    for (int k = 1; k <= p.degree(); ++k) {
      final Z value = p.coeff(k);
      if (!value.isZero()) {
        result.add(new Step(k, value));
      }
    }
    return result.toArray(new Step[0]);
  }

  private Z addSteps(final Z base, final Step[] steps, final int n, final int h) {
    Z result = base;
    for (final Step s : steps) {
      if (s.mDegree > n) {
        break;
      }
      final Z[] row = mRows.get(n - s.mDegree);
      if (h < row.length && !row[h].isZero()) {
        final Z term = row[h].multiply(s.mWeight);
        result = result.add(mExponential ? term.multiply(Binomial.binomial(n, s.mDegree)) : term);
      }
    }
    return result;
  }

  private void extend(final int n) {
    if (mUp.isEmpty()) {
      mLevel.add(steps(mLevelWeights.apply(0)));
      mUp.add(steps(mUpWeights.apply(1)));
      mAdvanceCost = mUp.get(0).length == 0 ? Long.MAX_VALUE : mUp.get(0)[0].mDegree;
    }
    while (mAdvanceCost <= n) {
      final int h = mLevel.size();
      mLevel.add(steps(mLevelWeights.apply(h)));
      final Step[] up = steps(mUpWeights.apply(h + 1));
      mUp.add(up);
      mAdvanceCost = up.length == 0 ? Long.MAX_VALUE : mAdvanceCost + up[0].mDegree;
    }
    final Z[] row = new Z[mLevel.size()];
    Z next = Z.ZERO;
    for (int h = row.length - 1; h >= 0; --h) {
      // Classify by the last step. Only a down step can have degree zero.
      final Z base = n == 0 && h == 0 ? Z.ONE : next;
      final Z level = addSteps(base, mLevel.get(h), n, h);
      row[h] = h == 0 ? level : addSteps(level, mUp.get(h - 1), n, h - 1);
      next = row[h];
    }
    mRows.add(row);
  }

  @Override
  public Z coeff(final long n) {
    if (n < 0) {
      return Z.ZERO;
    }
    final int index = Math.toIntExact(n);
    while (mRows.size() <= index) {
      extend(mRows.size());
    }
    return mRows.get(index)[0];
  }

  /**
   * Construct a monomial step weight.
   * @param weight coefficient
   * @param degree exponent
   * @return the polynomial
   */
  public static Polynomial<Z> monomial(final long weight, final int degree) {
    return Polynomial.create(Z.valueOf(weight)).shift(degree);
  }
}

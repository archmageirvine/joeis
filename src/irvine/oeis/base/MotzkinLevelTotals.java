package irvine.oeis.base;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Level and height totals for Motzkin and dispersed Dyck paths.
 * @author Gregory Morse
 */
public class MotzkinLevelTotals extends Sequence0 {

  /** Statistic aggregated over all paths of the given length. */
  public enum Statistic {
    /** Levels visited exactly once. */
    SINGLE_VISITS,
    /** Levels visited exactly twice. */
    DOUBLE_VISITS,
    /** Maximum heights of Motzkin paths. */
    HEIGHT,
    /** Number of levels visited by Motzkin paths. */
    LEVELS,
    /** Maximum heights of dispersed Dyck paths. */
    DISPERSED_HEIGHT
  }

  private final Statistic mStatistic;
  private final PathPowerCoefficients mPowers;
  private final List<Z> mWeights = new ArrayList<>();
  private long mDispersedPrefix = 0;
  private int mN = -1;

  /**
   * Construct the series.
   * @param statistic target statistic
   */
  protected MotzkinLevelTotals(final Statistic statistic) {
    mStatistic = statistic;
    mPowers = new PathPowerCoefficients(statistic != Statistic.DISPERSED_HEIGHT);
  }

  private static Z sigma(final int j) {
    return j < 1 ? Z.ZERO : Functions.SIGMA1.z(j);
  }

  private static Z countDivisors(final int j) {
    return j < 1 ? Z.ZERO : Functions.SIGMA0.z(j);
  }

  private static Z singleWeight(final int j) {
    // Sum over marked levels of squared first-arrival series:
    // (1-q^2)^2 * Sum_{d >= 1} sigma(d) q^(2d-2).
    return sigma(j + 1).subtract(sigma(j).multiply2()).add(sigma(j - 1));
  }

  private static Z pairs(final int j) {
    return j < 0 ? Z.ZERO : Functions.SIGMA.z(2, j + 2).subtract(sigma(j + 2)).divide2();
  }

  private static Z doubleWeight(final int k) {
    // Insert one excursion between the two visits. Above and below the
    // marked level give z*q, except for the forbidden lower excursions
    // crossing ground. Their correction is a third finite difference.
    final int j = k / 2;
    if ((k & 1) == 0) {
      return singleWeight(j);
    }
    final Z omitted = pairs(j).subtract(pairs(j - 1).multiply(3))
      .add(pairs(j - 2).multiply(3)).subtract(pairs(j - 3));
    return singleWeight(j).multiply2().subtract(omitted);
  }

  private static long dispersedKernel(final int k) {
    // Sum_{h >= 1} q^(2h)/(1 + q^(2h+1)).
    long count = 0;
    final int n = k + 1;
    for (int d = 3; d <= n; d += 2) {
      if (n % d == 0) {
        count += (n / d & 1) == 0 ? -1 : 1;
      }
    }
    return count;
  }

  private Z weight(final int k) {
    switch (mStatistic) {
      case SINGLE_VISITS:
        return (k & 1) == 0 ? singleWeight(k / 2) : Z.ZERO;
      case DOUBLE_VISITS:
        return doubleWeight(k);
      case HEIGHT:
      case LEVELS:
        if ((k & 1) == 0) {
          return Z.ZERO;
        }
        // The series for levels reached is q(1-q^2)/z times the
        // divisor-count series in q^2. Height omits the ground level.
        final int j = k / 2;
        if (j == 0 && mStatistic == Statistic.HEIGHT) {
          return Z.ZERO;
        }
        return countDivisors(j + 1).subtract(countDivisors(j));
      case DISPERSED_HEIGHT:
        // Multiply the signed series by (1+q^2)(1+q)/(1-q).
        mDispersedPrefix += dispersedKernel(k - 3);
        return Z.valueOf(4 * mDispersedPrefix + dispersedKernel(k)
          + 2 * dispersedKernel(k - 1) + 3 * dispersedKernel(k - 2));
      default:
        throw new IllegalStateException();
    }
  }

  @Override
  public Z next() {
    final int n = ++mN;
    final int degree;
    if (mStatistic == Statistic.HEIGHT || mStatistic == Statistic.LEVELS) {
      degree = n + 1;
    } else if (mStatistic == Statistic.DOUBLE_VISITS) {
      degree = n - 1;
    } else {
      degree = n;
    }
    if (degree < 0) {
      return Z.ZERO;
    }
    while (mPowers.degree() < degree) {
      mPowers.advance();
    }
    while (mWeights.size() <= degree) {
      mWeights.add(weight(mWeights.size()));
    }
    Z total = Z.ZERO;
    for (int k = 0; k <= degree; ++k) {
      final Z w = mWeights.get(k);
      if (!w.isZero()) {
        total = total.add(w.multiply(mPowers.coefficient(k)));
      }
    }
    return total;
  }
}

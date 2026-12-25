package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Factorial-scaled moments of finite exponential kernels.
 * @author Gregory Morse
 */
public final class FiniteExponentialKernels {
  private final List<List<Z>> mPowerSums = new ArrayList<>();
  private final List<List<Z>> mMoments = new ArrayList<>();
  private final List<Z[]> mBinomial = new ArrayList<>();

  private Z[] binomialRow(final int n) {
    while (mBinomial.size() <= n) {
      final int k = mBinomial.size();
      final Z[] row = new Z[k + 1];
      row[0] = Z.ONE;
      row[k] = Z.ONE;
      for (int j = 1; j < k; ++j) {
        row[j] = mBinomial.get(k - 1)[j - 1].add(mBinomial.get(k - 1)[j]);
      }
      mBinomial.add(row);
    }
    return mBinomial.get(n);
  }

  private Z powerSum(final int upper, final int degree) {
    while (mPowerSums.size() <= degree) {
      mPowerSums.add(new ArrayList<>(List.of(Z.ZERO)));
    }
    final List<Z> powers = mPowerSums.get(degree);
    while (powers.size() <= upper) {
      final int k = powers.size();
      powers.add(powers.get(k - 1).add(Z.valueOf(k).pow(degree)));
    }
    return powers.get(upper);
  }

  /**
   * Coefficient of x^n/n! in exp(Sum_{j=1..k} (exp(j*x)-1)/j).
   * @param n order of the coefficient
   * @param k upper summation bound
   * @return the moment
   */
  public Z moment(final int n, final int k) {
    while (mMoments.size() <= k) {
      mMoments.add(new ArrayList<>(List.of(Z.ONE)));
    }
    final List<Z> column = mMoments.get(k);
    while (column.size() <= n) {
      final int i = column.size();
      final Z[] choose = binomialRow(i - 1);
      Z sum = Z.ZERO;
      for (int j = 0; j < i; ++j) {
        sum = sum.add(choose[j].multiply(powerSum(k, j)).multiply(column.get(i - 1 - j)));
      }
      column.add(sum);
    }
    return column.get(n);
  }

  /**
   * Coefficient of x^n/n! in exp(c*x + (exp(k*x)-1)/k).
   * @param n order of the coefficient
   * @param k positive parameter
   * @param c shift of the first logarithmic coefficient
   * @return the moment
   */
  public Z shiftedMoment(final int n, final int k, final int c) {
    final Z[] values = new Z[n + 1];
    final Z[] log = new Z[n];
    values[0] = Z.ONE;
    for (int j = 0; j < n; ++j) {
      log[j] = j == 0 ? Z.valueOf(c + 1L) : Z.valueOf(k).pow(j);
    }
    for (int i = 1; i <= n; ++i) {
      Z sum = Z.ZERO;
      final Z[] choose = binomialRow(i - 1);
      for (int j = 0; j < i; ++j) {
        sum = sum.add(choose[j].multiply(log[j]).multiply(values[i - 1 - j]));
      }
      values[i] = sum;
    }
    return values[n];
  }

  /**
   * Coefficient of x^n/n! in 1/(1-Sum_{j=1..k} (exp(j*x)-1)/j).
   * @param n order of the coefficient
   * @param k upper summation bound
   * @return the coefficient
   */
  public Z reciprocal(final int n, final int k) {
    final Z[] values = new Z[n + 1];
    final Z[] log = new Z[n];
    values[0] = Z.ONE;
    for (int j = 0; j < n; ++j) {
      log[j] = powerSum(k, j);
    }
    for (int i = 1; i <= n; ++i) {
      Z sum = Z.ZERO;
      final Z[] choose = binomialRow(i);
      for (int j = 1; j <= i; ++j) {
        sum = sum.add(choose[j].multiply(log[j - 1]).multiply(values[i - j]));
      }
      values[i] = sum;
    }
    return values[n];
  }
}

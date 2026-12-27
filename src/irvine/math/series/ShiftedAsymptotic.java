package irvine.math.series;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Coefficients of an asymptotic expansion satisfying a shifted linear recurrence.
 * @author Gregory Morse
 */
public final class ShiftedAsymptotic {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Series<Z>> mWeights;
  private final List<Q> mCoefficients = new ArrayList<>();
  private final List<Series<Z>> mSums = new ArrayList<>();

  /**
   * Solve <code>F(x) = sum_j w_j(x) F(x/(1-jx))</code> with constant term 1.
   * The first weight must have constant term 1, all others 0, and the sum
   * of the linear coefficients must vanish.
   * @param weights weights in order starting at j = 1
   */
  public ShiftedAsymptotic(final List<Series<Z>> weights) {
    mWeights = new ArrayList<>(weights);
  }

  /**
   * Return the next coefficient, starting at the constant term.
   * @return coefficient
   */
  public Q next() {
    final int n = mCoefficients.size();
    // At degree n+1 the unknown term of degree n+1 cancels, leaving
    // n times the coefficient of degree n plus the known lower terms.
    Q sum = Q.ZERO;
    for (int k = 0; k < n; ++k) {
      sum = sum.add(mCoefficients.get(k).multiply(mSums.get(k).coeff(n + 1 - k)));
    }
    final Q value = n == 0 ? Q.ONE : sum.negate().divide(n);
    mCoefficients.add(value);
    Series<Z> s = RING.zero();
    for (int j = 0; j < mWeights.size(); ++j) {
      final Series<Z> w = mWeights.get(j);
      s = RING.add(s, w);
      mWeights.set(j, RING.divide(w, RING.create(Z.ONE, Z.valueOf(-j - 1))));
    }
    mSums.add(s);
    return value;
  }
}

package irvine.math.polynomial;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.z.Binomial;

/**
 * Rational coefficients of Faulhaber polynomials in Knuth's normalization.
 * @author Gregory Morse
 */
public final class KnuthFaulhaber {
  private final List<Q[]> mRows = new ArrayList<>();

  /**
   * The Faulhaber coefficient for row n and column k.
   * @param n row
   * @param k column
   * @param even true for the even-power normalization
   * @return the coefficient
   */
  public Q coefficient(final int n, final int k, final boolean even) {
    while (mRows.size() < n) {
      final int m = mRows.size() + 1;
      final Q[] row = new Q[m];
      row[0] = Q.ONE;
      for (int j = 1; j < m; ++j) {
        Q sum = Q.ZERO;
        for (int i = 0; i < j; ++i) {
          sum = sum.add(row[i].multiply(Binomial.binomial(m - i, 2L * j + 1 - 2L * i)));
        }
        row[j] = sum.divide(j - m);
      }
      mRows.add(row);
    }
    final Q value = mRows.get(n - 1)[k];
    return even ? value.multiply(n - k).divide(2L * n * (2L * n - 1)) : value;
  }
}

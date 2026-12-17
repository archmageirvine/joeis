package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Implicit ordinary series A with A(0) = A'(0) = 1.
 * Cache the coefficients of powers of A - 1 so that different exponents
 * in the same equation can share the convolutions.
 * @author Gregory Morse
 */
public abstract class ImplicitPowerSeries extends Sequence0 {

  private final List<Z[]> mRows = new ArrayList<>();

  /**
   * Return [x^k] A^p with the current unknown coefficient set to zero.
   * @param k degree
   * @param p exponent
   * @return coefficient
   */
  protected Z power(final int k, final long p) {
    if (k == 0) {
      return Z.ONE;
    }
    final Z[] row = mRows.get(k);
    Z sum = Z.ZERO;
    Z bin = Z.ONE;
    for (int j = 1; j <= k && j - 1 != p; ++j) {
      bin = bin.multiply(p - j + 1).divide(j);
      sum = sum.add(bin.multiply(row[j]));
    }
    return sum;
  }

  /**
   * Solve for the coefficient of degree n.
   * @param n degree, at least two
   * @return coefficient
   */
  protected abstract Z solve(int n);

  @Override
  public Z next() {
    final int n = mRows.size();
    final Z[] row = new Z[n + 1];
    mRows.add(row);
    if (n == 0) {
      return Z.ONE;
    }
    for (int k = 2; k <= n; ++k) {
      Z sum = Z.ZERO;
      for (int i = 1; i <= n - k + 1; ++i) {
        sum = sum.add(mRows.get(i)[1].multiply(mRows.get(n - i)[k - 1]));
      }
      row[k] = sum;
    }
    row[1] = Z.ZERO;
    row[1] = n == 1 ? Z.ONE : solve(n);
    return row[1];
  }
}

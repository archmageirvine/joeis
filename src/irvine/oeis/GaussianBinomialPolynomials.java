package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Coefficients and statistics of the Gaussian binomial polynomials.
 * @author Gregory Morse
 */
public final class GaussianBinomialPolynomials {

  /** Statistics of all polynomials with the same upper index. */
  public enum Statistic { MAXIMUM, SECOND_DISTINCT, MAXIMUM_SQUARE }

  private int mN;
  private Z[][] mRow = {{Z.ONE}};
  private int mSliceN = -1;
  private int mSliceK;
  private Z[] mSlice;

  private static void binomial(final Z[] a, final int k) {
    for (int j = a.length - 1; j >= k; --j) {
      a[j] = a[j].subtract(a[j - k]);
    }
  }

  /**
   * Expand a Gaussian binomial using the quotient of sparse products.
   * @param n upper index
   * @param k lower index
   * @param limit largest exponent needed
   * @return the coefficients in increasing order
   */
  public static Z[] polynomial(final int n, final int k, final int limit) {
    final int r = Math.min(k, n - k);
    final int degree = Math.multiplyExact(r, n - r);
    final Z[] a = new Z[Math.min(degree, limit) + 1];
    Arrays.fill(a, Z.ZERO);
    a[0] = Z.ONE;
    for (int j = 1; j <= r && j < a.length; ++j) {
      binomial(a, n - r + j);
      for (int i = j; i < a.length; ++i) {
        a[i] = a[i].add(a[i - j]);
      }
    }
    return a;
  }

  private static Z coefficient(final Z[] half, final int degree, final int exponent) {
    return exponent < 0 || exponent > degree ? Z.ZERO : half[Math.min(exponent, degree - exponent)];
  }

  /**
   * Extract a coefficient, caching the most recent polynomial.
   * @param n upper index
   * @param k lower index
   * @param exponent coefficient index
   * @return the coefficient
   */
  public Z slice(final int n, final int k, final int exponent) {
    final int degree = Math.multiplyExact(k, n - k);
    if (exponent < 0 || exponent > degree) {
      return Z.ZERO;
    }
    if (mSliceN != n || mSliceK != k) {
      mSlice = polynomial(n, k, degree / 2);
      mSliceN = n;
      mSliceK = k;
    }
    return coefficient(mSlice, degree, exponent);
  }

  private void update(final int n) {
    if (n < mN) {
      mN = 0;
      mRow = new Z[][] {{Z.ONE}};
    }
    while (mN < n) {
      ++mN;
      final Z[][] next = new Z[mN / 2 + 1][];
      next[0] = mRow[0];
      for (int k = 1; k < next.length; ++k) {
        final int width = mN - k;
        final int degree = Math.multiplyExact(k, width);
        final Z[] a = mRow[Math.min(k, width - 1)];
        final Z[] b = mRow[k - 1];
        final Z[] c = new Z[degree / 2 + 1];
        for (int j = 0; j < c.length; ++j) {
          c[j] = coefficient(a, degree - k, j).add(coefficient(b, degree - width, j - width));
        }
        next[k] = c;
      }
      mRow = next;
    }
  }

  private Z squareSum(final int k) {
    final Z[] p = mRow[k];
    Z total = Z.ZERO;
    for (final Z c : p) {
      total = total.add(c.square());
    }
    total = total.multiply2();
    return ((k * (mN - k)) & 1) == 0 ? total.subtract(p[p.length - 1].square()) : total;
  }

  /**
   * Sum the squares of the coefficients of a Gaussian binomial.
   * @param n upper index
   * @param k lower index
   * @return the sum
   */
  public Z squareSum(final int n, final int k) {
    update(n);
    return squareSum(Math.min(k, n - k));
  }

  /**
   * Find a coefficient statistic in a row of Gaussian binomials.
   * @param n upper index
   * @param statistic the statistic
   * @return its value
   */
  public Z statistic(final long n, final Statistic statistic) {
    update(Math.toIntExact(n));
    Z first = Z.ZERO;
    Z second = Z.ZERO;
    for (int k = 0; k < mRow.length; ++k) {
      if (statistic == Statistic.MAXIMUM_SQUARE) {
        // All these polynomials are symmetric. Cauchy-Schwarz bounds
        // any coefficient of the square by the middle coefficient.
        first = first.max(squareSum(k));
      } else {
        for (final Z c : mRow[k]) {
          final int cmp = c.compareTo(first);
          if (cmp > 0) {
            second = first;
            first = c;
          } else if (cmp < 0) {
            second = second.max(c);
          }
        }
      }
    }
    return statistic == Statistic.SECOND_DISTINCT ? second : first;
  }

  /**
   * Count binary words of a fixed length by their inversion number.
   * @param n word length
   * @param exponent number of inversions
   * @return the count
   */
  public Z binaryWords(final int n, final int exponent) {
    update(n);
    Z count = Z.ZERO;
    for (int k = 0; k < mRow.length; ++k) {
      final Z c = coefficient(mRow[k], k * (n - k), exponent);
      count = count.add(2 * k == n ? c : c.multiply2());
    }
    return count;
  }

  /**
   * Find the largest coefficient of the MacMahon q-Catalan polynomial.
   * @param n Catalan index
   * @return the largest coefficient
   */
  public static Z catalanMaximum(final long n) {
    final int m = Math.toIntExact(n);
    final int degree = Math.multiplyExact(m, m - 1) / 2;
    final Z[] a = polynomial(2 * m, m, degree);
    binomial(a, 1);
    Z max = Z.ZERO;
    for (int j = 0; j < a.length; ++j) {
      if (j > m) {
        a[j] = a[j].add(a[j - m - 1]);
      }
      max = max.max(a[j]);
    }
    return max;
  }
}

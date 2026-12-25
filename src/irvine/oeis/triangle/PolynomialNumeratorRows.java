package irvine.oeis.triangle;

import java.util.Arrays;
import java.util.function.IntFunction;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Coefficient rows of polynomial generating-function numerators.
 * @author Gregory Morse
 */
public class PolynomialNumeratorRows extends AbstractSequence {

  private final IntFunction<Z[]> mRows;
  private int mN;
  private Z[] mRow = new Z[0];
  private int mIndex = 0;
  private int mLength = 0;

  /**
   * Construct the sequence, omitting trailing zero coefficients.
   * @param offset flat offset
   * @param start index of first polynomial
   * @param rows generator of the ascending coefficients
   */
  protected PolynomialNumeratorRows(final int offset, final int start, final IntFunction<Z[]> rows) {
    super(offset);
    mN = start - 1;
    mRows = rows;
  }

  /**
   * Multiply the series of polynomial values by (1 - x)^(degree + 1).
   * @param degree upper bound on the polynomial degree
   * @param value value of the polynomial at nonnegative integers
   * @return numerator coefficients
   */
  protected static Z[] numerator(final int degree, final IntFunction<Z> value) {
    return difference(degree, degree + 1, 1, value);
  }

  /**
   * Return the requested prefix after multiplying a series by (1 - scale*x)^power.
   * @param degree largest output exponent
   * @param power exponent of the linear factor
   * @param scale coefficient scale in the linear factor
   * @param value original series coefficients
   * @return product prefix
   */
  protected static Z[] difference(final int degree, final int power, final int scale, final IntFunction<Z> value) {
    final Z[] row = new Z[degree + 1];
    for (int k = 0; k <= degree; ++k) {
      row[k] = value.apply(k);
    }
    for (int j = 0; j < power; ++j) {
      for (int k = degree; k > 0; --k) {
        row[k] = row[k].subtract(row[k - 1].multiply(scale));
      }
    }
    return row;
  }

  /**
   * Compute the numerator of the generating function of (a*j+b)^n.
   * @param n power
   * @param a slope
   * @param b intercept
   * @return numerator coefficients
   */
  protected static Z[] affine(final int n, final int a, final int b) {
    return numerator(n, j -> Z.valueOf((long) a * j + b).pow(n));
  }

  /**
   * Substitute a*x + x^d into a polynomial.
   * @param p source coefficients
   * @param a linear coefficient
   * @param d other exponent
   * @return result coefficients
   */
  protected static Z[] substitute(final Z[] p, final int a, final int d) {
    Z[] row = {p[p.length - 1]};
    for (int j = p.length - 2; j >= 0; --j) {
      final Z[] next = new Z[row.length + d];
      Arrays.fill(next, Z.ZERO);
      next[0] = p[j];
      for (int k = 0; k < row.length; ++k) {
        next[k + 1] = next[k + 1].add(row[k].multiply(a));
        next[k + d] = next[k + d].add(row[k]);
      }
      row = next;
    }
    return row;
  }

  /**
   * Multiply two finite coefficient rows.
   * @param a first polynomial
   * @param b second polynomial
   * @return product coefficients
   */
  protected static Z[] product(final Z[] a, final Z[] b) {
    final Z[] result = new Z[a.length + b.length - 1];
    Arrays.fill(result, Z.ZERO);
    for (int i = 0; i < a.length; ++i) {
      for (int j = 0; j < b.length; ++j) {
        result[i + j] = result[i + j].add(a[i].multiply(b[j]));
      }
    }
    return result;
  }

  /**
   * Coefficients of (1+x)^n.
   * @param n exponent
   * @return coefficient row
   */
  protected static Z[] binomial(final int n) {
    final Z[] row = new Z[n + 1];
    for (int k = 0; k <= n; ++k) {
      row[k] = Binomial.binomial(n, k);
    }
    return row;
  }

  /**
   * Linear combination of two polynomials.
   * @param a first polynomial
   * @param b second polynomial
   * @param u first coefficient
   * @param v second coefficient
   * @param den exact common divisor
   * @return result coefficients
   */
  protected static Z[] combine(final Z[] a, final Z[] b, final int u, final int v, final int den) {
    final Z[] row = new Z[Math.max(a.length, b.length)];
    for (int k = 0; k < row.length; ++k) {
      final Z x = k < a.length ? a[k].multiply(u) : Z.ZERO;
      final Z y = k < b.length ? b[k].multiply(v) : Z.ZERO;
      row[k] = x.add(y).divide(den);
    }
    return row;
  }

  /**
   * Square a polynomial.
   * @param p source polynomial
   * @return square coefficients
   */
  protected static Z[] square(final Z[] p) {
    return product(p, p);
  }

  /**
   * Substitute k*x for x and scale by a constant.
   * @param p coefficients to scale in place
   * @param sign constant factor
   * @param k variable scale
   * @return the scaled row
   */
  protected static Z[] scale(final Z[] p, final int sign, final int k) {
    Z v = Z.valueOf(sign);
    for (int j = 0; j < p.length; ++j) {
      p[j] = p[j].multiply(v);
      v = v.multiply(k);
    }
    return p;
  }

  /**
   * Transform coefficients in the basis x^j * (1-x)^(n-j).
   * @param n degree
   * @param value input basis coefficients
   * @return ordinary coefficients
   */
  protected static Z[] bernstein(final int n, final IntFunction<Z> value) {
    final Z[] result = new Z[n + 1];
    Arrays.fill(result, Z.ZERO);
    for (int j = 0; j <= n; ++j) {
      final Z v = value.apply(j);
      for (int k = 0; k <= n - j; ++k) {
        result[j + k] = result[j + k].signedAdd((k & 1) == 0, v.multiply(Binomial.binomial(n - j, k)));
      }
    }
    return result;
  }

  /**
   * Compute the rising or falling factorial polynomial in 2*x.
   * @param n degree
   * @param sign direction of the successive shifts
   * @return coefficients
   */
  protected static Z[] factorialPolynomial(final int n, final int sign) {
    Z[] row = {Z.ONE};
    for (int k = 0; k < n; ++k) {
      row = product(row, new Z[] {Z.valueOf((long) sign * k), Z.TWO});
    }
    return row;
  }

  /**
   * Compute the numerator of the series of powers of the shifted square sums.
   * @param n power
   * @return coefficients
   */
  protected static Z[] squareSumNumerator(final int n) {
    return numerator(3 * n, k -> Z.valueOf(k + 1L).multiply(k + 2L).multiply(2L * k + 3).divide(6).pow(n));
  }

  /**
   * Compute an entry of the Narayana triangle.
   * @param n row
   * @param k column
   * @return Narayana number
   */
  protected static Z narayana(final int n, final int k) {
    return Binomial.binomial(n, k).multiply(Binomial.binomial(n, k - 1)).divide(n);
  }

  /**
   * Polynomial recurrence with a monomial multiple of the previous row.
   * @param n row
   * @param slope slope of the shift
   * @param intercept intercept of the shift
   * @return coefficients
   */
  protected static Z[] shiftedRecurrence(final int n, final int slope, final int intercept) {
    Z[] a = {Z.ONE};
    if (n == 0) {
      return a;
    }
    Z[] b = {Z.ONE, Z.ONE};
    for (int j = 2; j <= n; ++j) {
      final int shift = slope * j + intercept;
      final Z[] c = new Z[b.length + shift];
      Arrays.fill(c, Z.ZERO);
      System.arraycopy(a, 0, c, 0, a.length);
      for (int k = 0; k < b.length; ++k) {
        c[k + shift] = c[k + shift].add(b[k]);
      }
      a = b;
      b = c;
    }
    return b;
  }

  @Override
  public Z next() {
    if (mIndex == mLength) {
      mRow = mRows.apply(++mN);
      mLength = mRow.length;
      while (mLength > 1 && mRow[mLength - 1].isZero()) {
        --mLength;
      }
      mIndex = 0;
    }
    return mRow[mIndex++];
  }
}

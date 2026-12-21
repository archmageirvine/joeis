package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Exact determinants of circulants specified by first rows or by elementary generating sequences.
 * @author Gregory Morse
 */
public final class CirculantDeterminant {

  private CirculantDeterminant() { }

  /**
   * Determinant of the right circulant with the given first row.
   * @param row first row
   * @return determinant
   */
  public static Z determinant(final Z[] row) {
    final int n = row.length;
    if (n == 0) {
      return Z.ONE;
    }
    final Z[][] a = new Z[n][n];
    for (int j = 0; j < n; ++j) {
      for (int i = 0; i < n; ++i) {
        a[i][(i + j) % n] = row[j];
      }
    }
    boolean positive = true;
    Z previous = Z.ONE;
    for (int i = 0; i + 1 < n; ++i) {
      int pivot = i;
      while (pivot < n && a[pivot][i].isZero()) {
        ++pivot;
      }
      if (pivot == n) {
        return Z.ZERO;
      }
      if (pivot != i) {
        final Z[] old = a[i];
        a[i] = a[pivot];
        a[pivot] = old;
        positive = !positive;
      }
      // Fraction-free elimination keeps all entries integral. The previous
      // pivot is the common factor in the new minors.
      final Z diagonal = a[i][i];
      for (int j = i + 1; j < n; ++j) {
        final Z entry = a[j][i];
        for (int k = i + 1; k < n; ++k) {
          a[j][k] = diagonal.multiply(a[j][k]).subtract(entry.multiply(a[i][k])).divide(previous);
        }
      }
      previous = diagonal;
    }
    return positive ? a[n - 1][n - 1] : a[n - 1][n - 1].negate();
  }

  /**
   * Compute the determinant using a row taken from another sequence.
   * @param n row length
   * @param source first-row data
   * @return determinant
   */
  public static Z fromSequence(final int n, final Sequence source) {
    final Z[] row = new Z[n];
    for (int j = 0; j < n; ++j) {
      row[j] = source.next();
    }
    return determinant(row);
  }

  private static Z recurrence(final long n, final Z atN, final Z atNext, final int p,
                              final int a0, final int a1, final Z traces) {
    // At n-th roots of unity, multiplying the row polynomial
    // by 1 - p*x - x^2 cancels all but its constant and linear terms.
    final Z u = Z.valueOf(a0).subtract(atN);
    final Z v = Z.valueOf(a1 - (long) p * a0).subtract(atNext).add(atN.multiply(p));
    final Z denominator = Z.ONE.subtract(traces).add((n & 1) == 0 ? 1 : -1);
    return u.pow(n).subtract(v.negate().pow(n)).divide(denominator);
  }

  /**
   * Determinant with first row containing the first n Lucas numbers.
   * @param n row length
   * @return determinant
   */
  public static Z lucas(final long n) {
    if (n == 0) {
      return Z.ONE;
    }
    final Z ln = Functions.LUCAS.z(n);
    return recurrence(n, ln, Functions.LUCAS.z(n + 1), 1, 2, 1, ln);
  }

  /**
   * Determinant with the first n Pell numbers rotated right once.
   * @param n row length
   * @return determinant
   */
  public static Z pell(final long n) {
    if (n == 0) {
      return Z.ONE;
    }
    final Z pn = Functions.PELL.z(n);
    final Z next = Functions.PELL.z(n + 1);
    final Z determinant = recurrence(n, pn, next, 2, 0, 1, next.subtract(pn).multiply2());
    // A392131 starts with rotation by one, whose column permutation has sign (-1)^(n-1).
    return (n & 1) == 0 ? determinant.negate() : determinant;
  }

  /**
   * Determinant with triangular numbers in the first row.
   * @param n row length
   * @param positive start with 1 rather than 0
   * @return determinant
   */
  public static Z triangular(final long n, final boolean positive) {
    if (n <= 1) {
      return n == 0 || positive ? Z.ONE : Z.ZERO;
    }
    final int shift = positive ? 2 : 0;
    final long low = n - 1 + shift;
    final long high = n + 1 + shift;
    final Z result = Z.valueOf(n).pow(n - 2)
      .multiply(Z.valueOf(high).pow(n).subtract(Z.valueOf(low).pow(n)))
      .multiply(n + 1).multiply(positive ? n + 2 : n - 1).divide(Z.SIX.shiftLeft(n));
    return (n & 1) == 0 ? result.negate() : result;
  }

  /**
   * Determinant with consecutive powers in the first row.
   * @param n row length
   * @param start base of the first power
   * @param power exponent
   * @return determinant
   */
  public static Z powers(final int n, final int start, final int power) {
    final Z[] row = new Z[n];
    for (int j = 0; j < n; ++j) {
      row[j] = Z.valueOf(j + (long) start).pow(power);
    }
    return determinant(row);
  }

  /**
   * Determinant of the circulant formed from binary digits.
   * @param n integer whose digits form the row
   * @return determinant
   */
  public static Z binaryDigits(final long n) {
    return determinant(CirculantPermanent.digits(n));
  }

  /**
   * Determinant of the circulant of the increasing divisors of n.
   * @param n integer supplying the divisors
   * @return determinant
   */
  public static Z divisors(final long n) {
    final List<Z> low = new ArrayList<>();
    final List<Z> high = new ArrayList<>();
    for (long d = 1; d <= n / d; ++d) {
      if (n % d == 0) {
        low.add(Z.valueOf(d));
        if (d != n / d) {
          high.add(Z.valueOf(n / d));
        }
      }
    }
    for (int j = high.size() - 1; j >= 0; --j) {
      low.add(high.get(j));
    }
    return determinant(low.toArray(new Z[0]));
  }

  /**
   * Determinant of the row of coefficients of (1-x)^n modulo x^order+1.
   * @param n power of (1-x)
   * @param order positive even size of the circulant
   * @return determinant
   */
  public static Z twistedBinomial(final int n, final int order) {
    final Z[] row = new Z[order];
    Arrays.fill(row, Z.ZERO);
    row[0] = Z.ONE;
    for (int i = 0; i < n; ++i) {
      final Z wrap = row[order - 1];
      for (int j = order - 1; j > 0; --j) {
        row[j] = row[j].subtract(row[j - 1]);
      }
      row[0] = row[0].add(wrap);
    }
    return determinant(row);
  }
}

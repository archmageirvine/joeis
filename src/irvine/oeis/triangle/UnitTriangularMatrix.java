package irvine.oeis.triangle;

import java.util.Arrays;
import java.util.function.BiFunction;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Power, logarithm and row reconstruction for unit lower triangular matrices.
 * @author Gregory Morse
 */
public final class UnitTriangularMatrix {

  private UnitTriangularMatrix() {
  }

  private static Z[] unitRow(final int n) {
    final Z[] row = new Z[n + 1];
    Arrays.fill(row, Z.ZERO);
    row[n] = Z.ONE;
    return row;
  }

  private static Z[] timesStrict(final Z[] row, final BiFunction<Integer, Integer, Z> entry, final int end) {
    final Z[] product = new Z[row.length];
    Arrays.fill(product, Z.ZERO);
    for (int j = 1; j <= end; ++j) {
      if (!row[j].isZero()) {
        for (int k = 0; k < j; ++k) {
          product[k] = product[k].add(row[j].multiply(entry.apply(j, k)));
        }
      }
    }
    return product;
  }

  /**
   * Compute row n of (I+N)^p, using only columns strictly below the diagonal of N.
   * @param entry entries of the unit lower triangular matrix
   * @param n row index
   * @param p integer exponent
   * @return row of the power
   */
  public static Z[] powerRow(final BiFunction<Integer, Integer, Z> entry, final int n, final long p) {
    final Z[] result = unitRow(n);
    Z[] row = result.clone();
    final Z power = Z.valueOf(p);
    Z choose = Z.ONE;
    for (int r = 1; r <= n && (p < 0 || r <= p); ++r) {
      row = timesStrict(row, entry, n - r + 1);
      choose = choose.multiply(power.subtract(r - 1)).divide(r);
      for (int k = 0; k <= n - r; ++k) {
        result[k] = result[k].add(choose.multiply(row[k]));
      }
    }
    return result;
  }

  private static Z integer(final Q value) {
    if (!value.isInteger()) {
      throw new ArithmeticException("Nonintegral triangle entry");
    }
    return value.num();
  }

  /**
   * Coefficients of (a+y)^n in increasing order of degree.
   * @param n exponent
   * @param a constant term
   * @return coefficient row
   */
  public static Z[] binomialRow(final int n, final long a) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    Z power = Z.ONE;
    for (int k = n - 1; k >= 0; --k) {
      power = power.multiply(a);
      row[k] = power.multiply(Binomial.binomial(n, k));
    }
    return row;
  }

  /**
   * Compute an integer row of log(I+N).
   * @param entry entries of the unit lower triangular matrix
   * @param n row index
   * @return row of the logarithm
   */
  public static Z[] logarithmRow(final BiFunction<Integer, Integer, Z> entry, final int n) {
    Z[] row = unitRow(n);
    final Q[] result = new Q[n];
    Arrays.fill(result, Q.ZERO);
    for (int r = 1; r <= n; ++r) {
      row = timesStrict(row, entry, n - r + 1);
      final long d = (r & 1) == 1 ? r : -r;
      for (int k = 0; k <= n - r; ++k) {
        result[k] = result[k].add(new Q(row[k], d));
      }
    }
    final Z[] values = new Z[n + 1];
    values[n] = Z.ZERO;
    for (int k = 0; k < n; ++k) {
      values[k] = integer(result[k]);
    }
    return values;
  }

  /**
   * Recover the next row of T from the prescribed row of T^p.
   * @param entry entries of the previously completed rows of T
   * @param powered next row of T^p, with diagonal one
   * @param p positive power for a noninitial row
   * @return next row of T
   */
  public static Z[] solvePowerRow(final BiFunction<Integer, Integer, Z> entry, final Z[] powered, final long p) {
    return solvePowerRow(entry, powered, Z.valueOf(p));
  }

  /**
   * Recover a row when the exponent need not fit in a long.
   * @param entry entries of the previously completed rows of T
   * @param powered next row of T^power, with diagonal one
   * @param power positive exponent for a noninitial row
   * @return next row of T
   */
  public static Z[] solvePowerRow(final BiFunction<Integer, Integer, Z> entry, final Z[] powered, final Z power) {
    final int n = powered.length - 1;
    if (n == 0) {
      return unitRow(0);
    }
    if (power.signum() <= 0) {
      throw new IllegalArgumentException("Positive power required");
    }
    final Q[] inverse = new Q[n];
    final Z[] coefficients = new Z[n];
    // For N = T - I, the powered off-diagonal row is
    // x * h(N0), h(z) = sum binomial(p,j+1)*z^j, where N0 uses old rows.
    Z choose = Z.ONE;
    for (int r = 0; r < n; ++r) {
      choose = choose.multiply(power.subtract(r)).divide(r + 1);
      coefficients[r] = choose;
    }
    inverse[0] = new Q(Z.ONE, power);
    for (int k = 1; k < n; ++k) {
      Q sum = Q.ZERO;
      for (int j = 1; j <= k && !coefficients[j].isZero(); ++j) {
        sum = sum.add(inverse[k - j].multiply(coefficients[j]));
      }
      inverse[k] = sum.negate().divide(power);
    }
    final Q[] result = new Q[n];
    Arrays.fill(result, Q.ZERO);
    Z[] row = Arrays.copyOf(powered, n);
    for (int r = 0; r < n; ++r) {
      for (int k = 0; k < n - r; ++k) {
        result[k] = result[k].add(inverse[r].multiply(row[k]));
      }
      row = timesStrict(row, entry, n - r - 1);
    }
    final Z[] values = unitRow(n);
    for (int k = 0; k < n; ++k) {
      values[k] = integer(result[k]);
    }
    return values;
  }
}

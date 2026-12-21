package irvine.oeis.partition;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts of standard Young tableaux for three explicit families of skew shapes.
 * @author Gregory Morse
 */
public final class SkewTableauCounts {

  private SkewTableauCounts() { }

  private static Z b(final long n) {
    return Functions.SUPERFACTORIAL.z(n - 1);
  }

  private static Z c(final long n) {
    Z doubleFactorial = Z.ONE;
    Z product = Z.ONE;
    for (long k = 1; k < n; ++k) {
      doubleFactorial = doubleFactorial.multiply(2 * k - 1);
      product = product.multiply(doubleFactorial);
    }
    return product;
  }

  /**
   * Count tableaux of shape (3n repeated 2n times, 2n repeated n times)/(n repeated n times).
   * @param n shape parameter
   * @return count of tableaux
   */
  public static Z twoWidths(final int n) {
    return Functions.FACTORIAL.z(7L * n * n).multiply(b(n).pow(5)).multiply(b(5L * n))
      .divide(b(2L * n).square().multiply(b(6L * n)));
  }

  /**
   * Count tableaux of the staircase of width 4n-1 minus a square of side n.
   * @param n shape parameter
   * @return count of tableaux
   */
  public static Z staircaseMinusSquare(final int n) {
    return Functions.FACTORIAL.z(n * (7L * n - 2)).multiply(b(n).pow(3))
      .multiply(b(3L * n)).multiply(c(n)).multiply(c(3L * n))
      .divide(b(2L * n).pow(3).multiply(c(2L * n).square()).multiply(c(4L * n)));
  }

  private static Z determinant(final Z[][] a) {
    // Fraction-free elimination of the scaled factorial matrix.
    final int size = a.length;
    Z divisor = Z.ONE;
    boolean positive = true;
    for (int i = 0; i + 1 < size; ++i) {
      if (a[i][i].isZero()) {
        int pivot = i + 1;
        while (pivot < size && a[pivot][i].isZero()) {
          ++pivot;
        }
        if (pivot == size) {
          return Z.ZERO;
        }
        final Z[] row = a[i];
        a[i] = a[pivot];
        a[pivot] = row;
        positive = !positive;
      }
      final Z diagonal = a[i][i];
      for (int j = i + 1; j < size; ++j) {
        for (int k = i + 1; k < size; ++k) {
          a[j][k] = a[j][k].multiply(diagonal).subtract(a[j][i].multiply(a[i][k])).divide(divisor);
        }
      }
      divisor = diagonal;
    }
    return positive ? a[size - 1][size - 1] : a[size - 1][size - 1].negate();
  }

  /**
   * Count tableaux between staircases of widths 2n-1 and n-1.
   * @param n shape parameter
   * @return count of tableaux
   */
  public static Z nestedStaircases(final int n) {
    if (n == 0) {
      return Z.ONE;
    }
    final int size = 2 * n - 1;
    final Z[][] a = new Z[size][size];
    Z scale = Z.ONE;
    for (int i = 0; i < size; ++i) {
      final int max = 2 * (size - i) - 1;
      final Z f = Functions.FACTORIAL.z(max);
      scale = scale.multiply(f);
      for (int j = 0; j < size; ++j) {
        final int k = size - 2 * i - Math.max(0, n - 1 - j) + j;
        a[i][j] = k < 0 ? Z.ZERO : f.divide(Functions.FACTORIAL.z(k));
      }
    }
    return determinant(a).multiply(Functions.FACTORIAL.z(n * (3L * n - 1) / 2)).divide(scale);
  }
}

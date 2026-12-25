package irvine.oeis.triangle;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Diagonally scaled Toeplitz triangles coming from powers of a linear series.
 * @author Gregory Morse
 */
public class ScaledToeplitzTriangle extends LambdaTriangle {

  /**
   * Construct the triangle.
   * @param power signed root degree, or zero for the geometric series
   * @param radix diagonal scaling base
   */
  protected ScaledToeplitzTriangle(final int power, final int radix) {
    super(0, (n, k) -> element(n, k, power, radix));
  }

  /**
   * Compute the element at row n and column k.
   * @param n row index
   * @param k column index
   * @param power signed root degree, or zero for the geometric series
   * @param radix diagonal scaling base
   * @return the scaled coefficient
   */
  public static Z element(final int n, final int k, final int power, final int radix) {
    final int m = n - k;
    Z value = Z.valueOf(radix).pow((long) m * (n + (long) k - 1) / 2);
    if (power != 0) {
      // The unscaled coefficient of x^m is binomial(1/power, m) * power^m
      // for positive power, and binomial(1/power, m) * (-power)^m * (-1)^m otherwise.
      for (int j = 0; j < m; ++j) {
        value = value.multiply(1 - (long) power * j);
      }
      value = value.divide(Functions.FACTORIAL.z(m));
    }
    return value;
  }
}

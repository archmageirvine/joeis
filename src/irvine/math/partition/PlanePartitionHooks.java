package irvine.math.partition;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Exact coefficient and hook-length tools for plane-partition counts.
 * @author Gregory Morse
 */
public final class PlanePartitionHooks {

  private PlanePartitionHooks() { }

  /**
   * Multiply the truncated coefficient vector by a geometric series.
   * @param coefficients coefficient vector to update
   * @param degree positive degree of the geometric ratio
   * @param limit final coefficient to update
   */
  public static void geometric(final Z[] coefficients, final int degree, final int limit) {
    for (int n = degree; n <= limit; ++n) {
      if (!coefficients[n - degree].isZero()) {
        coefficients[n] = coefficients[n].add(coefficients[n - degree]);
      }
    }
  }

  /**
   * Compute the initial coefficient vector of 1.
   * @param limit largest exponent
   * @return the coefficient vector
   */
  public static Z[] unit(final int limit) {
    final Z[] a = new Z[limit + 1];
    Arrays.fill(a, Z.ZERO);
    a[0] = Z.ONE;
    return a;
  }

  /**
   * Count standard tableaux of a partition shape using the hook lengths.
   * @param shape decreasing row lengths
   * @return number of tableaux of this shape
   */
  public static Z standard(final int[] shape) {
    Z hooks = Z.ONE;
    int total = 0;
    for (int i = 0; i < shape.length; ++i) {
      total += shape[i];
      for (int j = 0; j < shape[i]; ++j) {
        int k = i + 1;
        while (k < shape.length && shape[k] > j) {
          ++k;
        }
        hooks = hooks.multiply(shape[i] - j + k - i - 1L);
      }
    }
    return Functions.FACTORIAL.z(total).divide(hooks);
  }
}

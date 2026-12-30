package irvine.oeis.a216;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A216520 Triangular array read by rows, T(n,k) = number of partial functions on {1,2,...,n} with exactly k cycles.
 * @author Gregory Morse
 */
public class A216520 extends LambdaTriangle {

  /** Construct the sequence. */
  public A216520() {
    super(0, (n, k) -> count(n, k, 1));
  }

  /**
   * Count functions with k cycles by choosing their cyclic points.
   * @param n number of points
   * @param k number of cycles
   * @param sinks one for partial functions, zero for total functions
   * @return number of functions
   */
  public static Z count(final int n, final int k, final int sinks) {
    // Attach a rooted forest to a permutation of the cyclic points.
    Z sum = Functions.STIRLING1.z(n, k).abs();
    for (int j = k; j < n; ++j) {
      final Z forests = Z.valueOf(n + sinks).pow(n - j - 1).multiply(j + sinks);
      sum = sum.add(Binomial.binomial(n, j).multiply(Functions.STIRLING1.z(j, k).abs()).multiply(forests));
    }
    return sum;
  }
}

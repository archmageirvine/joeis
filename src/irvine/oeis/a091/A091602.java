package irvine.oeis.a091;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A091602 Triangle: T(n,k) is the number of partitions of n such that some part is repeated k times and no part is repeated more than k times.
 * @author Gregory Morse
 */
public class A091602 extends LambdaTriangle {

  // Multiply the partition generating function by Euler's product at x^k.
  private static Z below(final int n, final long k) {
    Z sum = Functions.PARTITIONS.z(n);
    for (long j = 1; k * j * (3 * j - 1) / 2 <= n; ++j) {
      Z term = Functions.PARTITIONS.z(n - k * j * (3 * j - 1) / 2);
      final long m = n - k * j * (3 * j + 1) / 2;
      if (m >= 0) {
        term = term.add(Functions.PARTITIONS.z(m));
      }
      sum = (j & 1) == 1 ? sum.subtract(term) : sum.add(term);
    }
    return sum;
  }

  /** Construct the sequence. */
  public A091602() {
    super(1, 1, 1, (n, k) -> k < 1 || k > n ? Z.ZERO : below(n, k + 1L).subtract(below(n, k)));
  }
}

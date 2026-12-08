package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A321440 Number of partitions of n into consecutive parts, all singletons except the largest.
 * @author Gregory Morse
 */
public class A321440 extends LambdaSequence {

  /** Construct the sequence. */
  public A321440() {
    super(0, A321440::count);
  }

  private static Z count(final long n) {
    if (n == 0) {
      return Z.ONE;
    }
    long count = 0;
    for (long k = 1; k * (k + 1) / 2 <= n; ++k) {
      // With k distinct sizes, largest b and length r, n = rb - T(k-1).
      // Both factors b and r must be at least k.
      final long target = n + k * (k - 1) / 2;
      for (long d = k; d * d <= target; ++d) {
        if (target % d == 0) {
          count += d * d == target ? 1 : 2;
        }
      }
    }
    return Z.valueOf(count);
  }
}

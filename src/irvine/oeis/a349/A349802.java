package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A349802 Triangle read by rows: T(n,k) is the number of binary Lyndon words of length n that begin with exactly k 0's. 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A349802 extends Triangle {

  private Z bounded(final int n, final int k) {
    // A circular word with zero runs of length at most k is a cycle
    // of blocks 1, 01, ..., 0^k 1. Count rooted cycles, then remove powers.
    final Z[] counts = new Z[n + 1];
    Z window = Z.ZERO;
    Z sum = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      counts[j] = j <= k + 1 ? window.add(j) : window;
      window = window.add(counts[j]);
      if (j > k + 1) {
        window = window.subtract(counts[j - k - 1]);
      }
      if (n % j == 0) {
        sum = sum.add(counts[j].multiply(Functions.MOBIUS.i(n / j)));
      }
    }
    return sum.divide(n);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n <= 1) {
      return Z.ONE;
    }
    return k == 0 ? Z.ZERO : bounded(n, k).subtract(bounded(n, k - 1));
  }
}

package irvine.oeis.a048;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A048284 For k &gt;= A048283(n), there are a(n) numbers expressible as a sum of exactly k-n k-gonal numbers.
 * @author Gregory Morse
 */
public class A048284 extends Sequence0 {

  protected int mN = -1;

  // A nonunit summand is (k-2)*T(j-1)+j. For fixed triangular part q,
  // find the least possible sum of indices. Gauss's three triangular
  // numbers give an upper bound sqrt(6*q)+3, hence the finite cutoff.
  @Override
  public Z next() {
    final int[] cost = new int[2 * ++mN + 24];
    int count = 0;
    for (int q = 1; q < cost.length; ++q) {
      cost[q] = 2 * q;
      for (int j = 3; j * (j - 1) / 2 <= q; ++j) {
        cost[q] = Math.min(cost[q], cost[q - j * (j - 1) / 2] + j);
      }
      // For large k, using q-1 copies of k and padding with ones
      // is optimal unless we can reach the next triangular layer q.
      if (cost[q] > q + 1 - mN) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}

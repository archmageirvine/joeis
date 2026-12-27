package irvine.oeis.a386;

import irvine.math.z.Z;
import irvine.oeis.a008.A008284;
import irvine.oeis.triangle.Triangle;

/**
 * A386584 Triangle read by rows where T(n,k) is the number of length k&gt;=0 integer partitions of n having no permutation without any adjacent equal parts (inseparable).
 * @author Gregory Morse
 */
public class A386584 extends Triangle {

  protected final A008284 mPartitions = new A008284();

  @Override
  protected Z compute(final int n, final int k) {
    // At most one part can occur more than ceil(k/2) times.
    if (k < 2) {
      return Z.ZERO;
    }
    final int r = (k + 1) / 2 + 1;
    if (r == k) {
      return n % k == 0 ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int i = n - r; i >= k - r; i -= r) {
      sum = sum.add(mPartitions.a(i, k - r));
    }
    return sum;
  }
}

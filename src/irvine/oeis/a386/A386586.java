package irvine.oeis.a386;

import irvine.math.z.Z;
import irvine.oeis.a008.A008284;
import irvine.oeis.triangle.Triangle;

/**
 * A386586 Triangle read by rows where T(n,k) is the number of integer partitions y of n into k parts such that any multiset whose multiplicities are the parts of y is inseparable.
 * @author Gregory Morse
 */
public class A386586 extends Triangle {

  protected final A008284 mPartitions = new A008284();

  @Override
  protected Z compute(final int n, final int k) {
    // At most one multiplicity can exceed ceil(n/2).
    if (k <= 1) {
      return k == 1 && n > 1 ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int i = k - 1; i < n / 2; ++i) {
      sum = sum.add(mPartitions.a(i, k - 1));
    }
    return sum;
  }
}

package irvine.oeis.a386;

import irvine.math.z.Z;

/**
 * A386583 Triangle read by rows where T(n,k) is the number of length k integer partitions of n having a permutation without any adjacent equal parts (separable).
 * @author Gregory Morse
 */
public class A386583 extends A386584 {

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    return mPartitions.a(n, k).subtract(super.compute(n, k));
  }
}

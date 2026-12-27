package irvine.oeis.a386;

import irvine.math.z.Z;

/**
 * A386585 Triangle read by rows where T(n,k) is the number of integer partitions y of n into k = 0..n parts such that any multiset whose multiplicities are the parts of y is separable.
 * @author Gregory Morse
 */
public class A386585 extends A386586 {

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    return mPartitions.a(n, k).subtract(super.compute(n, k));
  }
}

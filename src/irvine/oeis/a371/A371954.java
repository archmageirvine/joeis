package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.EqualBlockSums;
import irvine.oeis.triangle.Triangle;

/**
 * A371954 Triangle read by rows where T(n,k) is the number of integer partitions of n that can be partitioned into k multisets with equal sums (k-quanimous).
 * @author Gregory Morse
 */
public class A371954 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return EqualBlockSums.count(n, k);
  }
}

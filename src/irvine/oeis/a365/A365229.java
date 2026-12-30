package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a364.A364967;

/**
 * A365229 Sum over all k of 1/k! times the number of permutations of [n] for which the difference between the longest and the shortest cycle length is k.
 * @author Gregory Morse
 */
public class A365229 extends Sequence0 {

  private final A364967 mCounts = new A364967();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k <= Math.max(0, mN - 2); ++k) {
      sum = sum.add(mCounts.triangleElement(mN, k).divide(Functions.FACTORIAL.z(k)));
    }
    return sum;
  }
}

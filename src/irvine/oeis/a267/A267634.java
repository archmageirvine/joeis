package irvine.oeis.a267;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a275.A275364;

/**
 * A267634 Total number of nodes in a maximal connected component over all simple labeled graphs on n nodes.
 * @author Gregory Morse
 */
public class A267634 extends Sequence0 {

  private final A275364 mCounts = new A275364();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ONE.shiftLeft((long) mN * (mN - 1) / 2).multiply(mN);
    for (int k = 1; k < mN; ++k) {
      sum = sum.subtract(mCounts.triangleElement(mN, k));
    }
    return sum;
  }
}

package irvine.oeis.a244;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.tree.BinarySearchTreeHeights;

/**
 * A244108 Number T(n,k) of permutations of {1,2,...,n} that result in a binary search tree of height k; triangle T(n,k), k&gt;=0, k&lt;=n&lt;=2^k-1, read by columns.
 * @author Gregory Morse
 */
public class A244108 extends Sequence0 {
  private final BinarySearchTreeHeights mCounts = new BinarySearchTreeHeights();
  private int mN = -1;
  private int mHeight = 0;
  private int mMax = 0;

  @Override
  public Z next() {
    if (++mN > mMax) {
      mN = ++mHeight;
      mMax = Z.ONE.shiftLeft(mHeight).subtract(1).intValueExact();
    }
    return mCounts.exact(mN, mHeight);
  }
}

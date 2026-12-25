package irvine.oeis.a195;

import irvine.math.z.Z;
import irvine.oeis.tree.BinarySearchTreeHeights;
import irvine.oeis.triangle.Triangle;

/**
 * A195581 Number T(n,k) of permutations of {1,2,...,n} that result in a binary search tree of height k; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A195581 extends Triangle {
  private final BinarySearchTreeHeights mCounts = new BinarySearchTreeHeights();

  @Override
  protected Z compute(final int n, final int k) {
    return mCounts.exact(n, k);
  }
}

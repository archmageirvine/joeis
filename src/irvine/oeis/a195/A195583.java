package irvine.oeis.a195;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.tree.BinarySearchTreeHeights;

/**
 * A195583 Denominator of the average height of a binary search tree on n elements.
 * @author Gregory Morse
 */
public class A195583 extends Sequence0 {
  private final BinarySearchTreeHeights mCounts = new BinarySearchTreeHeights();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return new Q(mCounts.totalHeight(mN), mCounts.permutations(mN)).den();
  }
}

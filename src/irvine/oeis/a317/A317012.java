package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.tree.BinarySearchTreeHeights;

/**
 * A317012 Total number of elements in all permutations of [n], [n+1], ... that result in a binary search tree of height n.
 * @author Gregory Morse
 */
public class A317012 extends Sequence0 {
  private final BinarySearchTreeHeights mCounts = new BinarySearchTreeHeights();
  private int mN = -1;

  @Override
  public Z next() {
    return mCounts.columnSum(++mN, true);
  }
}

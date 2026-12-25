package irvine.oeis.a316;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.tree.BinarySearchTreeHeights;

/**
 * A316944 Total height of the binary search trees summed over all permutations of [n].
 * @author Gregory Morse
 */
public class A316944 extends Sequence0 {
  private final BinarySearchTreeHeights mCounts = new BinarySearchTreeHeights();
  private int mN = -1;

  @Override
  public Z next() {
    return mCounts.totalHeight(++mN);
  }
}

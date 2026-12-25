package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.tree.BinarySearchTreeHeights;

/**
 * A265846 Number of permutations of {1,2,...,2n} that result in a binary search tree of height n.
 * @author Gregory Morse
 */
public class A265846 extends Sequence0 {
  private final BinarySearchTreeHeights mCounts = new BinarySearchTreeHeights();
  private int mN = -1;

  @Override
  public Z next() {
    return mCounts.exact(2 * ++mN, mN);
  }
}

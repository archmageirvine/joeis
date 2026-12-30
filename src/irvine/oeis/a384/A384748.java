package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A384748 Number of rooted ordered trees with node weights summing to n, where the root has weight 0, non-root node weights are greater than 0, and no nodes have the same weight as their parent node.
 * @author Gregory Morse
 */
public class A384748 extends Sequence0 {

  private final A384747 mTrees = new A384747();
  private int mN = -1;

  @Override
  public Z next() {
    return mTrees.get(++mN, mN);
  }
}

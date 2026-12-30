package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a384.A384747;

/**
 * A382096 Number of rooted ordered trees with node weights summing to n, where the root has weight 0, non-root node weights are in {1,2,3}, and no nodes have the same weight as their parent node.
 * @author Gregory Morse
 */
public class A382096 extends Sequence0 {

  private final A384747 mTrees = new A384747();
  private int mN = -1;

  @Override
  public Z next() {
    return mTrees.get(++mN, Math.min(mN, 3));
  }
}

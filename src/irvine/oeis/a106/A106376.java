package irvine.oeis.a106;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.tree.UniformDepthBinaryTrees;

/**
 * A106376 Number of binary trees (each vertex has 0, or 1 left, or 1 right, or 2 children) with n edges and having all leaves at the same level.
 * @author Gregory Morse
 */
public class A106376 extends Sequence1 {
  private final UniformDepthBinaryTrees mCounts = new UniformDepthBinaryTrees();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int h = Integer.SIZE - Integer.numberOfLeadingZeros(mN + 1) - 1; h <= mN; ++h) {
      sum = sum.add(mCounts.get(h, mN));
    }
    return sum;
  }
}

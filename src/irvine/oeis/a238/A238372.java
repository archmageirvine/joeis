package irvine.oeis.a238;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.triangle.LabeledForestHeights;

/**
 * A238372 Number of labeled rooted trees with n nodes with every leaf at the same height.
 * @author Gregory Morse
 */
public class A238372 extends Sequence1 {
  private final LabeledForestHeights mCounts = new LabeledForestHeights(true);
  private int mN = 0;

  @Override
  public Z next() {
    return mCounts.uniformTrees(++mN);
  }
}

package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.LabeledBlockCounts;

/**
 * A372649 Total sum over all partitions of [n] of the number of maximal blocks.
 * @author Gregory Morse
 */
public class A372649 extends Sequence0 {

  private final LabeledBlockCounts mCounts = new LabeledBlockCounts();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mCounts.totalExtreme(mN, false);
  }
}

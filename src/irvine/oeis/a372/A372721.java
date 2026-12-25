package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.LabeledBlockCounts;

/**
 * A372721 Number of partitions of [n] having exactly one block of maximal size.
 * @author Gregory Morse
 */
public class A372721 extends Sequence0 {

  private final LabeledBlockCounts mCounts = new LabeledBlockCounts();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mCounts.extremeMultiplicity(mN, 1, false);
  }
}

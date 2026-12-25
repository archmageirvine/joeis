package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.LabeledBlockCounts;

/**
 * A372764 Number of partitions of [n] having exactly two blocks of minimal size.
 * @author Gregory Morse
 */
public class A372764 extends Sequence0 {

  private final LabeledBlockCounts mCounts = new LabeledBlockCounts();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mCounts.extremeMultiplicity(mN, 2, true);
  }
}

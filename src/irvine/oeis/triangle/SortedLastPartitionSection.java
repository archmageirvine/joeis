package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * List the parts in the last section of the modular partition table in sorted order.
 * @author Gregory Morse
 */
public class SortedLastPartitionSection extends Sequence1 {

  private final boolean mIncreasing;
  private int mN = 0;
  private int mK = 0;
  private Z mCount = Z.ZERO;

  /**
   * Construct the list of parts.
   * @param increasing true for increasing order
   */
  protected SortedLastPartitionSection(final boolean increasing) {
    mIncreasing = increasing;
  }

  @Override
  public Z next() {
    while (mCount.isZero()) {
      if (mK == (mIncreasing ? mN : 1) || mN == 0) {
        ++mN;
        mK = mIncreasing ? 1 : mN;
      } else {
        mK += mIncreasing ? 1 : -1;
      }
      mCount = LastPartitionSection.count(mN, mK);
    }
    mCount = mCount.subtract(1);
    return Z.valueOf(mK);
  }
}

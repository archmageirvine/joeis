package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Distinct partitions whose odd and even parts can be arranged alternately.
 * @author Gregory Morse
 */
public class AlternatingDistinctPartitions extends Sequence0 {

  private final DistinctParityCounts mCounts = new DistinctParityCounts();
  private final boolean mAllowEqual;
  private int mN = -1;

  /**
   * Construct the counts.
   * @param allowEqual true to include equal numbers of odd and even parts
   */
  protected AlternatingDistinctPartitions(final boolean allowEqual) {
    mAllowEqual = allowEqual;
  }

  @Override
  public Z next() {
    ++mN;
    final Z count = mCounts.difference(mN, -1).add(mCounts.difference(mN, 1));
    return mAllowEqual ? count.add(mCounts.difference(mN, 0)) : count;
  }
}

package irvine.oeis.partition;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Counts partitions of successive prescribed targets into prescribed part sizes.
 * @author Gregory Morse
 */
public class PartSizePartitionSubsequence extends AbstractSequence {
  private final Sequence mTargets;
  private final PartSizePartitions mPartitions;
  private int mN = -1;
  private Z mCount;

  /**
   * Choose the increasing targets and positive allowed part sizes.
   * @param offset sequence offset
   * @param targets nondecreasing nonnegative totals
   * @param parts nondecreasing positive part sizes
   */
  protected PartSizePartitionSubsequence(final int offset, final Sequence targets, final Sequence parts) {
    super(offset);
    mTargets = targets;
    mPartitions = new PartSizePartitions(0, parts);
  }

  @Override
  public Z next() {
    final int n = mTargets.next().intValueExact();
    while (mN < n) {
      mCount = mPartitions.next();
      ++mN;
    }
    return mCount;
  }
}

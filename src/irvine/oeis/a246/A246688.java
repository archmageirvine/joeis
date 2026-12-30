package irvine.oeis.a246;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A246688 Triangle in which n-th row lists lexicographically ordered increasing lists of parts of all partitions of n into distinct parts.
 * @author Gregory Morse
 */
public class A246688 extends Sequence1 {

  private int mN = 0;
  private DistinctPartsPartition mPartitions;
  private int[] mParts;
  private int mK = 0;

  /**
   * Advance to the next nonempty list in lexicographic order.
   * @return the parts in decreasing order
   */
  protected int[] nextList() {
    int[] parts = mPartitions == null ? null : mPartitions.next();
    if (parts == null) {
      mPartitions = new DistinctPartsPartition(++mN);
      parts = mPartitions.next();
    }
    return parts;
  }

  @Override
  public Z next() {
    if (mK == 0) {
      mParts = nextList();
      mK = mParts.length;
    }
    return Z.valueOf(mParts[--mK]);
  }
}

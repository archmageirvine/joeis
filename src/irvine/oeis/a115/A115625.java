package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.recur.BlockSizePartitions;

/**
 * A115625 Number of partitions of {1,...,n} into block sizes a power of 2.
 * @author Gregory Morse
 */
public class A115625 extends Sequence0 {

  private final BlockSizePartitions mCounts = new BlockSizePartitions(1, Integer.MAX_VALUE, k -> Integer.bitCount(k) == 1, false);
  private int mN = -1;

  @Override
  public Z next() {
    return mCounts.count(++mN);
  }
}

package irvine.oeis.a390;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A390746 Number of strict integer partitions of n &gt; 0 such that the least part plus the greatest part is odd.
 * @author Gregory Morse
 */
public class A390746 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A390746() {
    super(1, false, p -> strict(p) && ((p[0] ^ PartitionUtils.min(p)) & 1) != 0);
  }
}

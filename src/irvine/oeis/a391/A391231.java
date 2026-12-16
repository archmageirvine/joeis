package irvine.oeis.a391;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A391231 Number of strict integer partitions of n &gt; 0 such that the least and greatest parts are not both odd (equivalently, their product is even).
 * @author Gregory Morse
 */
public class A391231 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A391231() {
    super(1, false, p -> strict(p) && (p[0] & PartitionUtils.min(p) & 1) == 0);
  }
}

package irvine.oeis.a391;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A391225 Number of integer partitions of n such that the least and greatest parts are both even or both odd.
 * @author Gregory Morse
 */
public class A391225 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A391225() {
    super(1, false, p -> ((p[0] ^ PartitionUtils.min(p)) & 1) == 0);
  }
}

package irvine.oeis.a360;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A360069 Number of integer partitions of n whose multiset of multiplicities has integer mean.
 * @author Gregory Morse
 */
public class A360069 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A360069() {
    super(0, false, p -> p.length % PartitionUtils.distinctCount(p) == 0);
  }
}

package irvine.oeis.a359;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A359898 Number of strict integer partitions of n whose parts do not have the same mean as median.
 * @author Gregory Morse
 */
public class A359898 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A359898() {
    super(0, false, p -> strict(p) && !centered(p));
  }
}

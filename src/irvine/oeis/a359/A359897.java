package irvine.oeis.a359;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A359897 Number of strict integer partitions of n whose parts have the same mean as median.
 * @author Gregory Morse
 */
public class A359897 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A359897() {
    super(0, false, p -> strict(p) && centered(p));
  }
}

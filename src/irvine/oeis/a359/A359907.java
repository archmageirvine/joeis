package irvine.oeis.a359;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A359907 Number of strict integer partitions of n with integer median.
 * @author Gregory Morse
 */
public class A359907 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A359907() {
    super(0, false, p -> strict(p) && (median2(p) & 1) == 0);
  }
}

package irvine.oeis.a361;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A361391 Number of strict integer partitions of n with non-integer mean.
 * @author Gregory Morse
 */
public class A361391 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A361391() {
    super(0, true, p -> strict(p) && sum(p) % p.length != 0);
  }
}

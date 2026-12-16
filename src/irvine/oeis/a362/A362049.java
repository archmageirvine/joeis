package irvine.oeis.a362;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A362049 Number of integer partitions of n such that (length) = 2*(median).
 * @author Gregory Morse
 */
public class A362049 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A362049() {
    super(1, false, p -> p.length == median2(p));
  }
}

package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A363726 Number of odd-length integer partitions of n with a unique mode.
 * @author Gregory Morse
 */
public class A363726 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A363726() {
    super(0, false, p -> (p.length & 1) != 0 && mode(p) != 0);
  }
}

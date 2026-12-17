package irvine.oeis.a340;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A340385 Number of integer partitions of n into an odd number of parts, the greatest of which is odd.
 * @author Gregory Morse
 */
public class A340385 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A340385() {
    super(1, false, p -> (p.length & p[0] & 1) != 0);
  }
}

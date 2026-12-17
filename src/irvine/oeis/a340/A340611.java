package irvine.oeis.a340;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A340611 Number of integer partitions of n of length 2^k where k is the greatest part.
 * @author Gregory Morse
 */
public class A340611 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A340611() {
    super(0, true, p -> p[0] < Integer.SIZE - 1 && p.length == 1 << p[0]);
  }
}

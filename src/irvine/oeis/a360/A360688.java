package irvine.oeis.a360;

import irvine.oeis.PartitionDifferenceSequence;

/**
 * A360688 Number of integer partitions of n with integer median of 0-appended first differences.
 * @author Gregory Morse
 */
public class A360688 extends PartitionDifferenceSequence {

  /** Construct the sequence. */
  public A360688() {
    super(1, false, p -> integralMedian(p, false));
  }
}

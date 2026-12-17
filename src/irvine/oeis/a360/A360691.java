package irvine.oeis.a360;

import irvine.oeis.PartitionDifferenceSequence;

/**
 * A360691 Number of integer partitions of n with non-integer median of 0-prepended first differences.
 * @author Gregory Morse
 */
public class A360691 extends PartitionDifferenceSequence {

  /** Construct the sequence. */
  public A360691() {
    super(1, false, p -> !integralMedian(p, false));
  }
}

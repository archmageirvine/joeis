package irvine.oeis.a343;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A343342 Number of integer partitions of n with no part dividing or divisible by all the others.
 * @author Gregory Morse
 */
public class A343342 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A343342() {
    super(0, true, p -> !leastDivides(p) && !greatestMultiple(p));
  }
}

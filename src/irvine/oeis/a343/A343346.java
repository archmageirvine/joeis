package irvine.oeis.a343;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A343346 Number of integer partitions of n that are empty, have smallest part not dividing all the others, or greatest part not divisible by all the others.
 * @author Gregory Morse
 */
public class A343346 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A343346() {
    super(0, true, p -> !leastDivides(p) || !greatestMultiple(p));
  }
}

package irvine.oeis.a343;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A343344 Number of integer partitions of n that are either empty, or do not have smallest part dividing all the others, but do have greatest part divisible by all the others.
 * @author Gregory Morse
 */
public class A343344 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A343344() {
    super(0, true, p -> !leastDivides(p) && greatestMultiple(p));
  }
}

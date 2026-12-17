package irvine.oeis.a343;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A343380 Number of strict integer partitions of n with no part dividing all the others but with a part divisible by all the others.
 * @author Gregory Morse
 */
public class A343380 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A343380() {
    super(0, true, p -> strict(p) && !leastDivides(p) && greatestMultiple(p));
  }
}

package irvine.oeis.a343;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A343381 Number of strict integer partitions of n with a part dividing all the others but no part divisible by all the others.
 * @author Gregory Morse
 */
public class A343381 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A343381() {
    super(0, true, p -> strict(p) && leastDivides(p) && !greatestMultiple(p));
  }
}

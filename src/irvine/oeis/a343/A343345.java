package irvine.oeis.a343;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A343345 Number of integer partitions of n that are empty, or have smallest part dividing all the others, but do not have greatest part divisible by all the others.
 * @author Gregory Morse
 */
public class A343345 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A343345() {
    super(0, true, p -> leastDivides(p) && !greatestMultiple(p));
  }
}

package irvine.oeis.a343;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A343379 Number of strict integer partitions of n with no part dividing or divisible by all the other parts.
 * @author Gregory Morse
 */
public class A343379 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A343379() {
    super(0, true, p -> strict(p) && !leastDivides(p) && !greatestMultiple(p));
  }
}

package irvine.oeis.a343;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A343378 Number of strict integer partitions of n that are empty or such that (1) the smallest part divides every other part and (2) the greatest part is divisible by every other part.
 * @author Gregory Morse
 */
public class A343378 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A343378() {
    super(0, true, p -> strict(p) && leastDivides(p) && greatestMultiple(p));
  }
}

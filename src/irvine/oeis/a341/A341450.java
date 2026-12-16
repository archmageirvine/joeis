package irvine.oeis.a341;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A341450 Number of strict integer partitions of n that are empty or have smallest part not dividing all the others.
 * @author Gregory Morse
 */
public class A341450 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A341450() {
    super(0, true, p -> strict(p) && !leastDivides(p));
  }
}

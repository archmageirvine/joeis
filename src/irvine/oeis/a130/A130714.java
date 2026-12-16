package irvine.oeis.a130;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A130714 Number of partitions of n such that every part divides the largest part and such that the smallest part divides every part.
 * @author Gregory Morse
 */
public class A130714 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A130714() {
    super(1, false, p -> leastDivides(p) && greatestMultiple(p));
  }
}

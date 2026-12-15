package irvine.oeis.a343;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A343344
 * @author Gregory Morse
 */
public class A343344 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A343344() {
    super(0, true, p -> !leastDivides(p) && greatestMultiple(p));
  }
}

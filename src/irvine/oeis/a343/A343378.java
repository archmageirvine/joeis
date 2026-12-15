package irvine.oeis.a343;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A343378
 * @author Gregory Morse
 */
public class A343378 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A343378() {
    super(0, true, p -> strict(p) && leastDivides(p) && greatestMultiple(p));
  }
}

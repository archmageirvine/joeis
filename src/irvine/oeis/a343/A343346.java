package irvine.oeis.a343;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A343346
 * @author Gregory Morse
 */
public class A343346 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A343346() {
    super(0, true, p -> !leastDivides(p) || !greatestMultiple(p));
  }
}

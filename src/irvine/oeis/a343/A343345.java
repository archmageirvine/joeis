package irvine.oeis.a343;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A343345
 * @author Gregory Morse
 */
public class A343345 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A343345() {
    super(0, true, p -> leastDivides(p) && !greatestMultiple(p));
  }
}

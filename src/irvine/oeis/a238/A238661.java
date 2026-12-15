package irvine.oeis.a238;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A238661
 * @author Gregory Morse
 */
public class A238661 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A238661() {
    super(1, false, p -> deviation(p, 2) > 0);
  }
}

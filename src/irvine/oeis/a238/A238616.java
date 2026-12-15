package irvine.oeis.a238;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A238616
 * @author Gregory Morse
 */
public class A238616 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A238616() {
    super(1, false, p -> deviation(p, 1) < 0);
  }
}

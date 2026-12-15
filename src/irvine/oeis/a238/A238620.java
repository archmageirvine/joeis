package irvine.oeis.a238;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A238620
 * @author Gregory Morse
 */
public class A238620 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A238620() {
    super(1, false, p -> deviation(p, 1) >= 0);
  }
}

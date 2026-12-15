package irvine.oeis.a238;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A238658
 * @author Gregory Morse
 */
public class A238658 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A238658() {
    super(1, false, p -> deviation(p, 2) < 0);
  }
}

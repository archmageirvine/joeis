package irvine.oeis.a238;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A238659
 * @author Gregory Morse
 */
public class A238659 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A238659() {
    super(1, false, p -> deviation(p, 2) <= 0);
  }
}

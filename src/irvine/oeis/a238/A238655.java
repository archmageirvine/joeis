package irvine.oeis.a238;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A238655
 * @author Gregory Morse
 */
public class A238655 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A238655() {
    super(1, false, p -> deviation(p, 3) > 0);
  }
}

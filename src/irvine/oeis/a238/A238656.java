package irvine.oeis.a238;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A238656
 * @author Gregory Morse
 */
public class A238656 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A238656() {
    super(1, false, p -> deviation(p, 4) > 0);
  }
}

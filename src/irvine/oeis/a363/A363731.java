package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A363731
 * @author Gregory Morse
 */
public class A363731 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A363731() {
    super(0, false, p -> modalMean(p) && mode(p) == 0);
  }
}

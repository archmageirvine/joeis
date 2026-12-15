package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A363724
 * @author Gregory Morse
 */
public class A363724 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A363724() {
    super(1, false, p -> modalMean(p));
  }
}

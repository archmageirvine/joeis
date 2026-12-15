package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A363745
 * @author Gregory Morse
 */
public class A363745 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A363745() {
    super(0, false, p -> sum(p) / p.length == 2);
  }
}

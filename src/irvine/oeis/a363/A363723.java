package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A363723
 * @author Gregory Morse
 */
public class A363723 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A363723() {
    super(0, false, p -> sum(p) == (long) mode(p) * p.length);
  }
}

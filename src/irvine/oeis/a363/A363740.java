package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A363740
 * @author Gregory Morse
 */
public class A363740 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A363740() {
    super(1, false, p -> median2(p) == 2L * mode(p));
  }
}

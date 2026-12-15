package irvine.oeis.a359;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A359894
 * @author Gregory Morse
 */
public class A359894 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A359894() {
    super(0, false, p -> !centered(p));
  }
}

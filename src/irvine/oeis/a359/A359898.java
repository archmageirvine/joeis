package irvine.oeis.a359;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A359898
 * @author Gregory Morse
 */
public class A359898 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A359898() {
    super(0, false, p -> strict(p) && !centered(p));
  }
}

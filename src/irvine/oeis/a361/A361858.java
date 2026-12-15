package irvine.oeis.a361;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A361858
 * @author Gregory Morse
 */
public class A361858 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A361858() {
    super(1, false, p -> p[0] < median2(p));
  }
}

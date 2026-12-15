package irvine.oeis.a361;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A361906
 * @author Gregory Morse
 */
public class A361906 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A361906() {
    super(1, false, p -> (long) p.length * p[0] >= 2 * sum(p));
  }
}

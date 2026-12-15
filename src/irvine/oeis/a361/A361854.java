package irvine.oeis.a361;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A361854
 * @author Gregory Morse
 */
public class A361854 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A361854() {
    super(1, false, p -> strict(p) && (long) p.length * p[0] == 2 * sum(p));
  }
}

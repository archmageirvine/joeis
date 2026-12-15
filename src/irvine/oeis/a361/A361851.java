package irvine.oeis.a361;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A361851
 * @author Gregory Morse
 */
public class A361851 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A361851() {
    super(1, false, p -> (long) p.length * p[0] <= 2 * sum(p));
  }
}

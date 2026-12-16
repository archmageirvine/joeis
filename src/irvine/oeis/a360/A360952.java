package irvine.oeis.a360;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A360952 Number of strict integer partitions of n with non-integer median; a(0) = 1.
 * @author Gregory Morse
 */
public class A360952 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A360952() {
    super(0, true, p -> strict(p) && (median2(p) & 1) != 0);
  }
}

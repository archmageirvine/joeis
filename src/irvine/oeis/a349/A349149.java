package irvine.oeis.a349;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A349149 Number of even-length integer partitions of n with at most one odd part in the conjugate partition.
 * @author Gregory Morse
 */
public class A349149 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A349149() {
    super(0, true, p -> (p.length & 1) == 0 && alternating(p) <= 1);
  }
}

package irvine.oeis.a118;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A118301 Number of partitions of n into distinct parts with largest part congruent to n modulo 2.
 * @author Gregory Morse
 */
public class A118301 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A118301() {
    super(1, false, p -> strict(p) && (p[0] & 1) == (sum(p) & 1));
  }
}

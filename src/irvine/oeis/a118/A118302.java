package irvine.oeis.a118;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A118302 Number of partitions of n into distinct parts with largest part not congruent to n modulo 2.
 * @author Gregory Morse
 */
public class A118302 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A118302() {
    super(1, false, p -> strict(p) && (p[0] & 1) != (sum(p) & 1));
  }
}

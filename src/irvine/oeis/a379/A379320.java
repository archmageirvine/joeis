package irvine.oeis.a379;

import irvine.oeis.PartitionPrimeStatistics;

/**
 * A379320 Number of integer partitions of n whose product is a multiple of n + 1.
 * @author Gregory Morse
 */
public class A379320 extends PartitionPrimeStatistics {

  /** Construct the sequence. */
  public A379320() {
    super(0, true, p -> product(p, false).mod(sum(p) + 1) == 0);
  }
}

package irvine.oeis.a379;

import irvine.oeis.PartitionPrimeStatistics;

/**
 * A379734 Number of integer partitions of n into parts &gt; 1 whose product is a multiple of n.
 * @author Gregory Morse
 */
public class A379734 extends PartitionPrimeStatistics {

  /** Construct the sequence. */
  public A379734() {
    super(1, false, p -> p[p.length - 1] > 1 && product(p, false).mod(sum(p)) == 0);
  }
}

package irvine.oeis.a330;

import irvine.oeis.PartitionPrimeStatistics;

/**
 * A330950 Number of integer partitions of n whose Heinz number (product of primes of parts) is divisible by n.
 * @author Gregory Morse
 */
public class A330950 extends PartitionPrimeStatistics {

  /** Construct the sequence. */
  public A330950() {
    super(1, false, p -> product(p, true).mod(sum(p)) == 0);
  }
}

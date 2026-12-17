package irvine.oeis.a330;

import irvine.oeis.PartitionPrimeStatistics;

/**
 * A330953 Number of integer partitions of n whose Heinz number (product of primes of parts) is divisible by their sum of primes of parts.
 * @author Gregory Morse
 */
public class A330953 extends PartitionPrimeStatistics {

  /** Construct the sequence. */
  public A330953() {
    super(1, false, p -> product(p, true).mod(primeSum(p)) == 0);
  }
}

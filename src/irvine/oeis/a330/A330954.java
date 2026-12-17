package irvine.oeis.a330;

import irvine.oeis.PartitionPrimeStatistics;

/**
 * A330954 Number of integer partitions of n whose product is divisible by the sum of primes of their parts.
 * @author Gregory Morse
 */
public class A330954 extends PartitionPrimeStatistics {

  /** Construct the sequence. */
  public A330954() {
    super(1, false, p -> product(p, false).mod(primeSum(p)) == 0);
  }
}

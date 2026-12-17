package irvine.oeis.a331;

import irvine.oeis.PartitionPrimeStatistics;

/**
 * A331379 Number of integer partitions of n whose sum of primes of parts is divisible by n.
 * @author Gregory Morse
 */
public class A331379 extends PartitionPrimeStatistics {

  /** Construct the sequence. */
  public A331379() {
    super(1, false, p -> primeSum(p) % sum(p) == 0);
  }
}

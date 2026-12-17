package irvine.oeis.a331;

import irvine.oeis.PartitionPrimeStatistics;

/**
 * A331381 Number of integer partitions of n whose sum of primes of parts is divisible by their product of parts.
 * @author Gregory Morse
 */
public class A331381 extends PartitionPrimeStatistics {

  /** Construct the sequence. */
  public A331381() {
    super(0, true, p -> {
      long sum = primeSum(p);
      for (final int v : p) {
        if (sum % v != 0) {
          return false;
        }
        sum /= v;
      }
      return true;
    });
  }
}

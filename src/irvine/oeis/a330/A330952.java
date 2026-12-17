package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.PartitionPrimeStatistics;

/**
 * A330952 Number of integer partitions of n whose Heinz number (product of primes of parts) is divisible by all parts.
 * @author Gregory Morse
 */
public class A330952 extends PartitionPrimeStatistics {

  /** Construct the sequence. */
  public A330952() {
    super(0, true, p -> {
      final Z heinz = product(p, true);
      for (final int v : p) {
        if (heinz.mod(v) != 0) {
          return false;
        }
      }
      return true;
    });
  }
}

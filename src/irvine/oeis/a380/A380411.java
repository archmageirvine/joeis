package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.PartitionPrimeStatistics;

/**
 * A380411 Number of integer partitions of n such that the product of parts is greater than the sum of primes indexed by the parts.
 * @author Gregory Morse
 */
public class A380411 extends PartitionPrimeStatistics {

  /** Construct the sequence. */
  public A380411() {
    super(0, true, p -> product(p, false).compareTo(Z.valueOf(primeSum(p))) > 0);
  }
}

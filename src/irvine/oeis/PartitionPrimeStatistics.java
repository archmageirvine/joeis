package irvine.oeis;

import java.util.function.Predicate;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Statistics of a partition and the primes indexed by its parts.
 * @author Gregory Morse
 */
public class PartitionPrimeStatistics extends PartitionStatisticsSequence {

  /**
   * Construct the sequence.
   * @param offset first index
   * @param empty include the empty partition
   * @param predicate test on nonempty partitions
   */
  protected PartitionPrimeStatistics(final int offset, final boolean empty, final Predicate<int[]> predicate) {
    super(offset, empty, predicate);
  }

  /** Sum of the primes indexed by the parts. */
  protected static long primeSum(final int[] p) {
    long sum = 0;
    for (final int v : p) {
      sum = Math.addExact(sum, Functions.PRIME.l(v));
    }
    return sum;
  }

  /** Product of the parts or of the primes they index. */
  protected static Z product(final int[] p, final boolean primes) {
    Z prod = Z.ONE;
    for (final int v : p) {
      prod = prod.multiply(primes ? Functions.PRIME.l(v) : v);
    }
    return prod;
  }
}

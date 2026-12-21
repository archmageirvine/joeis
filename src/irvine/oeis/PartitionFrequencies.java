package irvine.oeis;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.math.partition.PartitionUtils;
import irvine.math.z.Z;

/**
 * Lengths obtained by repeatedly replacing a partition by its multiplicities.
 * @author Gregory Morse
 */
public final class PartitionFrequencies {

  private PartitionFrequencies() { }

  /**
   * Return the omega-sequence, including the final singleton length.
   * @param partition parts grouped by value
   * @return successive lengths, empty for the empty partition
   */
  public static int[] omega(final int[] partition) {
    final IntStream.Builder lengths = IntStream.builder();
    int[] p = partition;
    while (p.length > 0) {
      lengths.add(p.length);
      if (p.length == 1) {
        break;
      }
      p = PartMultiplicityStatistics.sortedRuns(p);
    }
    return lengths.build().toArray();
  }

  /**
   * Return the omega-sequence of a Heinz number.
   * @param n positive integer
   * @return successive lengths
   */
  public static int[] omega(final long n) {
    return omega(HeinzPartitionSequence.partition(n));
  }

  /**
   * Return the omega-sequence of a factorial using Legendre's formula.
   * @param n factorial argument
   * @return successive lengths
   */
  public static int[] factorial(final long n) {
    final IntStream.Builder parts = IntStream.builder();
    for (long p = 2; p <= n; p = Functions.NEXT_PRIME.l(p)) {
      for (long m = n / p; m > 0; m /= p) {
        for (long j = 0; j < m; ++j) {
          parts.add(Math.toIntExact(p));
        }
      }
    }
    return omega(parts.build().toArray());
  }

  /**
   * Compute the Heinz number of a partition.
   * @param p partition
   * @return product of the primes indexed by its parts
   */
  public static Z heinz(final int[] p) {
    Z product = Z.ONE;
    for (final int part : p) {
      product = product.multiply(Functions.PRIME.z(part));
    }
    return product;
  }

  /**
   * Count distinct multiplicities in a partition.
   * @param p partition in decreasing order
   * @return number of different multiplicities
   */
  public static int distinctCounts(final int[] p) {
    return PartitionUtils.distinctCount(PartMultiplicityStatistics.sortedRuns(p));
  }

  /**
   * Test whether the parts cover an initial interval.
   * @param p nonempty partition in decreasing order
   * @return whether every integer up to the largest part occurs
   */
  public static boolean initial(final int[] p) {
    return PartMultiplicityStatistics.initial(p);
  }
}

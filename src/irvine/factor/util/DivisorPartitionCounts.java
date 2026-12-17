package irvine.factor.util;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;

/**
 * Counts of subsets of the divisors with a prescribed sum.
 * @author Gregory Morse
 */
public final class DivisorPartitionCounts {

  private DivisorPartitionCounts() { }

  // Coefficient of x^target in the product of (1+x^d) over proper divisors.
  private static Z count(final FactorSequence fs, final int target) {
    if (target == 0) {
      return Z.ONE;
    }
    final Z[] divisors = fs.divisorsSorted();
    // With k factors each coefficient is below 2^k. Use 63-bit limbs so a carry fits in a long.
    final long[][] ways = new long[(divisors.length + 61) / 63][target + 1];
    ways[0][0] = 1;
    int high = 0;
    for (int k = 0; k < divisors.length - 1 && divisors[k].compareTo(target) <= 0; ++k) {
      final int d = divisors[k].intValueExact();
      high = (int) Math.min(target, (long) high + d);
      if (k < 63) {
        for (int s = high; s >= d; --s) {
          ways[0][s] += ways[0][s - d];
        }
      } else {
        for (int s = high; s >= d; --s) {
          long carry = 0;
          for (int j = 0; j <= k / 63; ++j) {
            final long sum = ways[j][s] + ways[j][s - d] + carry;
            ways[j][s] = sum & Long.MAX_VALUE;
            carry = sum >>> 63;
          }
        }
      }
    }
    Z result = Z.ZERO;
    for (int j = ways.length - 1; j >= 0; --j) {
      result = result.shiftLeft(63).add(ways[j][target]);
    }
    return result;
  }

  /**
   * Count partitions of n into distinct divisors (A033630).
   * @param n positive integer
   * @return the number of partitions
   */
  public static Z partitions(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z excess = fs.sigma().subtract(n).subtract(n);
    // Apart from {n}, count either the chosen proper divisors or their complement.
    return excess.signum() < 0 ? Z.ONE : count(fs, excess.min(Z.valueOf(n)).intValueExact()).add(1);
  }

  /**
   * Count unordered equal-sum bipartitions of the divisors (A083206).
   * @param n positive integer
   * @return the number of bipartitions
   */
  public static Z equalPartitions(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z total = fs.sigma();
    // Identify each partition by the other divisors on the side containing n.
    final Z target = total.divide2().subtract(n);
    return total.isOdd() || target.signum() < 0 ? Z.ZERO : count(fs, target.intValueExact());
  }
}

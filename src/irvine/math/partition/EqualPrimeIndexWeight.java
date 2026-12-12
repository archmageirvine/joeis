package irvine.math.partition;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Equal-weight blocks of partitions encoded by a Heinz number.
 * @author Gregory Morse
 */
public final class EqualPrimeIndexWeight {

  private EqualPrimeIndexWeight() {
  }

  private static Z weight(final Z n) {
    return new PrimeIndexPartition(n).weight();
  }

  private static Z ways(final Z[] divisors, final Map<Z, Integer> index, final List<Z> factors) {
    final Z[] counts = new Z[divisors.length];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    for (final Z f : factors) {
      // This is the unbounded coin-change calculation on divisors:
      // adjoining f changes divisor d/f to d, in ascending order.
      for (int j = 1; j < divisors.length; ++j) {
        final Z[] qr = divisors[j].divideAndRemainder(f);
        if (qr[1].isZero()) {
          counts[j] = counts[j].add(counts[index.get(qr[0])]);
        }
      }
    }
    return counts[counts.length - 1];
  }

  private static Z factorizations(final Z n, final boolean all) {
    if (n.isOne()) {
      return all ? Z.ONE : Z.ZERO;
    }
    final Z total = weight(n);
    final Z[] divisors = Jaguar.factor(n).divisorsSorted();
    final Map<Z, Integer> index = new HashMap<>();
    final Map<Z, List<Z>> groups = new TreeMap<>();
    index.put(Z.ONE, 0);
    for (int j = 1; j < divisors.length - 1; ++j) {
      final Z d = divisors[j];
      index.put(d, j);
      final Z w = weight(d);
      if (total.mod(w).isZero()) {
        groups.computeIfAbsent(w, k -> new ArrayList<>()).add(d);
      }
    }
    index.put(n, divisors.length - 1);
    Z result = Z.ONE; // The factorization with one factor.
    for (final Map.Entry<Z, List<Z>> e : groups.entrySet()) {
      final Z count = ways(divisors, index, e.getValue());
      if (!all && !count.isZero()) {
        return total.divide(e.getKey());
      }
      result = result.add(count);
    }
    return result;
  }

  /**
   * Count unordered factorizations into factors having a common weight.
   * @param n number to factor
   * @return the count, including the empty factorization of one
   */
  public static Z count(final Z n) {
    return factorizations(n, true);
  }

  /**
   * Determine the largest length of a factorization into equal-weight factors.
   * @param n number to factor
   * @return maximum length
   */
  public static Z maxLength(final Z n) {
    return factorizations(n, false);
  }

  /**
   * Count divisors having the same weight as the complementary divisor.
   * @param n number to factor
   * @return the count (both divisors of an unequal pair are counted)
   */
  public static Z balancedDivisors(final Z n) {
    final Z total = weight(n);
    if (total.isOdd()) {
      return Z.ZERO;
    }
    final Z half = total.divide2();
    long count = 0;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (weight(d).equals(half)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }

  /**
   * Test the common weight of the prime indices themselves.
   * @param n Heinz number of a strict, non-singleton partition
   * @param sameLength require equal lengths as well as equal weights
   * @return true for the empty partition or a matching strict non-singleton
   */
  public static boolean nested(final Z n, final boolean sameLength) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    if (primes.length == 1 || !fs.isSquareFree()) {
      return false;
    }
    Z first = null;
    int length = 0;
    for (final Z p : primes) {
      final PrimeIndexPartition partition = new PrimeIndexPartition(Functions.PRIME_PI.z(p));
      final Z weight = partition.weight();
      if (first == null) {
        first = weight;
        length = partition.length();
      } else if (!first.equals(weight) || sameLength && length != partition.length()) {
        return false;
      }
    }
    return true;
  }
}

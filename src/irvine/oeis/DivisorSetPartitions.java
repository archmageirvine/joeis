package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.factor.util.FactorUtils;
import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;

/**
 * Splits divisor sets under sum, reciprocal and product conditions.
 * @author Gregory Morse
 */
public final class DivisorSetPartitions {

  private DivisorSetPartitions() {
  }

  private static long[] divisors(final long n, final boolean unitary) {
    return unitary ? FactorUtils.unitaryDivisors(n).stream().mapToLong(Z::longValueExact).toArray()
      : ZUtils.toLong(Jaguar.factor(n).divisorsSorted());
  }

  private static long[] prefix(final long[] parts) {
    final long[] sums = new long[parts.length + 1];
    for (int k = 0; k < parts.length; ++k) {
      sums[k + 1] = Math.addExact(sums[k], parts[k]);
    }
    return sums;
  }

  private static Z reachable(final long[] parts, final int length, final long target) {
    final Z mask = Z.ONE.shiftLeft(target + 1).subtract(1);
    Z sums = Z.ONE;
    for (int k = 0; k < length && parts[k] <= target; ++k) {
      sums = sums.or(sums.shiftLeft(parts[k])).and(mask);
    }
    return sums;
  }

  private static boolean subset(final long[] parts, final long[] prefix, final int length, final long target) {
    if (target == 0) {
      return true;
    }
    if (target < 0 || target > prefix[length]) {
      return false;
    }
    final long half = Math.min(target, prefix[length] - target);
    if (half != target) {
      return subset(parts, prefix, length, half);
    }
    if (target <= 16000000) {
      final Z mask = Z.ONE.shiftLeft(target + 1).subtract(1);
      Z sums = Z.ONE;
      for (int k = 0; k < length && parts[k] <= target; ++k) {
        sums = sums.or(sums.shiftLeft(parts[k])).and(mask);
        if (sums.testBit((int) target)) {
          return true;
        }
      }
      return false;
    }
    final long d = parts[length - 1];
    return subset(parts, prefix, length - 1, target - d) || subset(parts, prefix, length - 1, target);
  }

  private static boolean fill(final long[] parts, final long[] prefix, final int length, final long[] left) {
    int start = 0;
    while (start < left.length && left[start] == 0) {
      ++start;
    }
    if (left.length - start <= 1) {
      return true;
    }
    if (left.length - start == 2) {
      return subset(parts, prefix, length, left[start]);
    }
    final long value = parts[length - 1];
    for (int k = start; k < left.length; ++k) {
      if (left[k] >= value && (k == start || left[k] != left[k - 1])) {
        final long[] next = left.clone();
        next[k] -= value;
        Arrays.sort(next);
        if (fill(parts, prefix, length - 1, next)) {
          return true;
        }
      }
    }
    return false;
  }

  /**
   * Test whether the divisors split into the specified number of equal-sum groups.
   * @param n number to obtain divisors from
   * @param groups number of groups
   * @return whether the partition exists
   */
  public static boolean layers(final long n, final int groups) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z sigma = fs.sigma();
    if (sigma.mod(groups) != 0 || sigma.compareTo(Z.valueOf(n).multiply(groups)) < 0) {
      return false;
    }
    final long[] d = ZUtils.toLong(fs.divisorsSorted());
    final long[] left = new long[groups];
    Arrays.fill(left, sigma.divide(groups).longValueExact());
    return fill(d, prefix(d), d.length, left);
  }

  /**
   * Test equal-sum bisection after removing 1.
   * @param n number to obtain divisors from
   * @param proper remove n as well
   * @return whether two nonempty parts with equal sum exist
   */
  public static boolean withoutUnit(final long n, final boolean proper) {
    final long[] all = divisors(n, false);
    final int last = all.length - (proper ? 1 : 0);
    if (last < 3) {
      return false;
    }
    final long[] d = Arrays.copyOfRange(all, 1, last);
    final long[] sums = prefix(d);
    final long total = sums[d.length];
    return (total & 1) == 0 && subset(d, sums, d.length - 1, total / 2 - d[d.length - 1]);
  }

  /**
   * Test equal-sum bisection with reciprocal divisors on opposite sides.
   * @param n number to obtain divisors from
   * @param unitary use only the unitary divisors
   * @return whether such a split exists
   */
  public static boolean reciprocalPairs(final long n, final boolean unitary) {
    final long[] d = divisors(n, unitary);
    if ((d.length & 1) != 0) {
      return false; // The middle divisor would have to be on both sides.
    }
    final long[] differences = new long[d.length / 2];
    for (int k = 0; k < differences.length; ++k) {
      differences[k] = d[d.length - 1 - k] - d[k];
    }
    // Choose the smaller member in every pair, then select which pair
    // contributions to increase by their difference.
    Arrays.sort(differences);
    final long[] sums = prefix(differences);
    final long total = sums[differences.length];
    return (total & 1) == 0 && subset(differences, sums, differences.length, total / 2);
  }

  /**
   * Test if some subset of divisors sums to the specified target.
   * @param n number to obtain divisors from
   * @param target desired sum
   * @return whether the subset exists
   */
  public static boolean divisorSubset(final long n, final long target) {
    final long[] d = divisors(n, false);
    return subset(d, prefix(d), d.length, target);
  }

  /**
   * Test whether both sides can have square sums.
   * @param n number to obtain divisors from
   * @return whether such a split exists
   */
  public static boolean squareSums(final long n) {
    final long[] d = divisors(n, false);
    final long[] sums = prefix(d);
    final long total = sums[d.length];
    final long half = total / 2;
    Z packed = null;
    for (long r = 0, end = Functions.SQRT.l(half); r <= end; ++r) {
      final long square = r * r;
      if (Predicates.SQUARE.is(total - square)) {
        if (packed == null && half <= 4000000) {
          packed = reachable(d, d.length, half);
        }
        if (packed == null ? subset(d, sums, d.length, square) : packed.testBit((int) square)) {
          return true;
        }
      }
    }
    return false;
  }

  private static boolean product(final long[] parts, final int k, final int size, final Z target) {
    if (target.isOne()) {
      return size <= 0 || size == 1 && k > 0;
    }
    if (k <= 1 || size == 0 || size > k) {
      return false;
    }
    final Z d = Z.valueOf(parts[k - 1]);
    return target.mod(d).isZero() && product(parts, k - 1, size < 0 ? -1 : size - 1, target.divide(d))
      || product(parts, k - 1, size, target);
  }

  /**
   * Test if the divisors split into two parts with equal products.
   * @param n number to obtain divisors from
   * @param equalSize require the same cardinality on both sides
   * @return whether the product split exists
   */
  public static boolean equalProducts(final long n, final boolean equalSize) {
    final long[] d = divisors(n, false);
    if (equalSize && (d.length & 1) != 0) {
      return false;
    }
    // Pair d with n/d. A square n with an odd number of divisors leaves
    // its square root as an unpaired factor.
    Z total = Z.valueOf(n).pow(d.length / 2);
    if ((d.length & 1) != 0) {
      total = total.multiply(Functions.SQRT.l(n));
    }
    final Z[] root = total.sqrtAndRemainder();
    final Z value = Z.valueOf(n);
    return root[1].isZero() && root[0].mod(value).isZero()
      && product(d, d.length - 1, equalSize ? d.length / 2 - 1 : -1, root[0].divide(value));
  }

  private static long coprimeSmall(final long[] d, final int k, final long sum, final long offset, final long modulus) {
    if (k == 0) {
      return Functions.GCD.l(Math.abs(sum - offset), modulus) == 1 ? 1 : 0;
    }
    return coprimeSmall(d, k - 1, sum, offset, modulus) + coprimeSmall(d, k - 1, sum + d[k - 1], offset, modulus);
  }

  /**
   * Count complementary divisor subsets with coprime sums or deficiencies.
   * @param n number to obtain divisors from
   * @param deficiency apply the gcd test to n minus each sum
   * @return the number of unordered splits
   */
  public static Z coprime(final long n, final boolean deficiency) {
    final long[] d = divisors(n, false);
    final int length = d.length - 1;
    // Anchor the largest divisor in one block; let s be the other sum.
    final long sum = prefix(d)[length];
    final long offset = deficiency ? n : 0;
    final long modulus = deficiency ? Math.abs(n - sum) : Math.addExact(n, sum);
    if (length <= 14) {
      return Z.valueOf(coprimeSmall(d, length, 0, offset, modulus));
    }
    Z count = Z.ZERO;
    if (sum <= 4000000) {
      final Z[] sums = new Z[(int) sum + 1];
      sums[0] = Z.ONE;
      int reach = 0;
      for (int k = 0; k < length; ++k) {
        final int value = (int) d[k];
        reach += value;
        for (int s = reach; s >= value; --s) {
          final Z old = sums[s - value];
          if (old != null) {
            sums[s] = sums[s] == null ? old : sums[s].add(old);
          }
        }
      }
      for (int s = 0; s <= reach; ++s) {
        if (sums[s] != null && Functions.GCD.l(Math.abs(s - offset), modulus) == 1) {
          count = count.add(sums[s]);
        }
      }
    } else {
      Map<Long, Z> sums = Map.of(0L, Z.ONE);
      for (int k = 0; k < length; ++k) {
        final long value = d[k];
        final Map<Long, Z> next = new HashMap<>(sums);
        sums.forEach((s, ways) -> next.merge(s + value, ways, Z::add));
        sums = next;
      }
      for (final Map.Entry<Long, Z> entry : sums.entrySet()) {
        if (Functions.GCD.l(Math.abs(entry.getKey() - offset), modulus) == 1) {
          count = count.add(entry.getValue());
        }
      }
    }
    return count;
  }
}

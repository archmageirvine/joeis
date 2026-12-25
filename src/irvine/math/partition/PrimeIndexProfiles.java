package irvine.math.partition;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Statistics of the multiset of prime indices and its iterated factorization.
 * @author Gregory Morse
 */
public final class PrimeIndexProfiles {

  /** Rules for choosing one divisor of each part. */
  public enum Choice {
    /** Count all ordered choices. */
    ALL,
    /** Count distinct output multisets. */
    MULTISET,
    /** Count choices with weakly increasing outputs. */
    INCREASING
  }

  private PrimeIndexProfiles() { }

  /**
   * Recover the parts of the partition with the given Heinz number.
   * @param n Heinz number
   * @return the parts in increasing order with multiplicity
   */
  public static Z[] parts(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] result = new Z[Math.toIntExact(fs.bigOmega())];
    int from = 0;
    for (final Z p : fs.toZArray()) {
      final int to = from + fs.getExponent(p);
      Arrays.fill(result, from, to, Functions.PRIME_PI.z(p));
      from = to;
    }
    return result;
  }

  /**
   * Relative weight of the partition compared with its largest part.
   * @param n Heinz number
   * @return weight divided by largest part, or zero for the empty partition
   */
  public static Q relativeWeight(final long n) {
    final Z[] parts = parts(Z.valueOf(n));
    Z total = Z.ZERO;
    for (final Z k : parts) {
      total = total.add(k);
    }
    return parts.length == 0 ? Q.ZERO : new Q(total, parts[parts.length - 1]);
  }

  /**
   * Number of parts that are prime.
   * @param n Heinz number
   * @return count including repetitions
   */
  public static long primeParts(final Z n) {
    return Arrays.stream(parts(n)).filter(Z::isPrime).count();
  }

  /**
   * Test the prime indices of the parts against divisibility of the Heinz number.
   * @param n Heinz number
   * @param divides true if every second-level index must divide n, false if none may divide n
   * @return true if the condition holds
   */
  public static boolean secondLevelDivisibility(final Z n, final boolean divides) {
    for (final Z k : parts(n)) {
      for (final Z v : parts(k)) {
        if (n.mod(v).isZero() != divides) {
          return false;
        }
      }
    }
    return true;
  }

  /**
   * Concatenate the prime-index partitions of each part.
   * @param n Heinz number
   * @return the second-level parts in traversal order
   */
  public static Z[] secondLevel(final Z n) {
    return Arrays.stream(parts(n)).flatMap(k -> Arrays.stream(parts(k))).toArray(Z[]::new);
  }

  /**
   * Count positional profiles of second-level parts without duplicates.
   * @param n Heinz number
   * @return true if distinct second-level parts have distinct multiplicity vectors
   */
  public static boolean distinctProfiles(final Z n) {
    final Z[] first = parts(n);
    final Map<Z, List<Integer>> profiles = new HashMap<>();
    for (int k = 0; k < first.length; ++k) {
      for (final Z v : parts(first[k])) {
        profiles.computeIfAbsent(v, key -> new ArrayList<>()).add(k);
      }
    }
    return new HashSet<>(profiles.values()).size() == profiles.size();
  }

  /**
   * Count repeated part arrangements.
   * @param n Heinz number
   * @return number of distinct permutations of the parts
   */
  public static Z permutations(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    Z result = Functions.FACTORIAL.z(fs.bigOmega());
    for (final Z p : fs.toZArray()) {
      result = result.divide(Functions.FACTORIAL.z(fs.getExponent(p)));
    }
    return result;
  }

  private static void collect(final Z[][] divisors, final int k, final List<Z> word, final Set<List<Z>> multisets) {
    if (k == divisors.length) {
      final List<Z> copy = new ArrayList<>(word);
      Collections.sort(copy);
      multisets.add(copy);
      return;
    }
    for (final Z d : divisors[k]) {
      word.add(d);
      collect(divisors, k + 1, word, multisets);
      word.remove(word.size() - 1);
    }
  }

  /**
   * Count choices of one divisor of each part.
   * @param n Heinz number
   * @param mode rule for comparing choices
   * @return number of choices
   */
  public static Z divisorChoices(final Z n, final Choice mode) {
    final Z[] parts = parts(n);
    if (mode == Choice.ALL) {
      Z total = Z.ONE;
      for (final Z p : parts) {
        total = total.multiply(Functions.TAU.z(p));
      }
      return total;
    }
    final Z[][] divisors = new Z[parts.length][];
    for (int k = 0; k < parts.length; ++k) {
      divisors[k] = Jaguar.factor(parts[k]).divisorsSorted();
    }
    if (mode == Choice.MULTISET) {
      final Set<List<Z>> multisets = new HashSet<>();
      collect(divisors, 0, new ArrayList<>(), multisets);
      return Z.valueOf(multisets.size());
    }
    Z[] values = {Z.ONE};
    Z[] previous = {Z.ONE};
    for (final Z[] ds : divisors) {
      final Z[] ways = new Z[ds.length];
      Z prefix = Z.ZERO;
      int j = 0;
      for (int k = 0; k < ds.length; ++k) {
        while (j < previous.length && previous[j].compareTo(ds[k]) <= 0) {
          prefix = prefix.add(values[j++]);
        }
        ways[k] = prefix;
      }
      values = ways;
      previous = ds;
    }
    Z total = Z.ZERO;
    for (final Z v : values) {
      total = total.add(v);
    }
    return total;
  }

  /**
   * Count divisors by the sum of their prime indices.
   * @param n Heinz number
   * @return coefficient array from zero through the weight of the partition
   */
  public static Z[] divisorWeights(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    Z[] weights = {Z.ONE};
    for (final Z p : fs.toZArray()) {
      final int part = Functions.PRIME_PI.i(p);
      final int exponent = fs.getExponent(p);
      final Z[] next = new Z[weights.length + Math.multiplyExact(part, exponent)];
      Arrays.fill(next, Z.ZERO);
      for (int j = 0; j <= exponent; ++j) {
        for (int k = 0; k < weights.length; ++k) {
          next[j * part + k] = next[j * part + k].add(weights[k]);
        }
      }
      weights = next;
    }
    return weights;
  }
}

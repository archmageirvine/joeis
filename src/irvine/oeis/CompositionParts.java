package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.IntPredicate;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Transformations and statistics on the parts of a standard composition.
 * @author Gregory Morse
 */
public final class CompositionParts {

  /** Adjacent comparisons that continue a run. */
  public enum RunType {
    /** Equal parts. */
    EQUAL(2),
    /** Unequal adjacent parts. */
    UNEQUAL(5),
    /** Weak increase. */
    NONDECREASING(6),
    /** Strict increase. */
    INCREASING(4),
    /** Weak decrease. */
    NONINCREASING(3),
    /** Strict decrease. */
    DECREASING(1);

    private final int mMask;

    RunType(final int mask) {
      mMask = mask;
    }

    private boolean continues(final int left, final int right) {
      return (mMask & (1 << (1 + Integer.compare(right, left)))) != 0;
    }
  }

  private CompositionParts() {
  }

  /**
   * Encode a positive composition in standard order.
   * @param parts composition parts
   * @return its rank
   */
  public static Z rank(final int[] parts) {
    Z result = Z.ZERO;
    for (final int part : parts) {
      result = result.multiply2().add(1).shiftLeft(part - 1);
    }
    return result;
  }

  /**
   * Get the Heinz number encoding the parts as prime indices.
   * @param parts composition parts
   * @return the corresponding product of primes
   */
  public static Z heinz(final int[] parts) {
    Z result = Z.ONE;
    for (final int part : parts) {
      result = result.multiply(Functions.PRIME.z(part));
    }
    return result;
  }

  /**
   * List prime indices with multiplicity.
   * @param n positive integer
   * @return the prime indices in ascending order
   */
  public static int[] primeIndices(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final int[] result = new int[Math.toIntExact(fs.bigOmega())];
    int lo = 0;
    for (final Z p : fs.toZArray()) {
      final int hi = lo + fs.getExponent(p);
      Arrays.fill(result, lo, hi, Functions.PRIME_PI.z(p).intValueExact());
      lo = hi;
    }
    return result;
  }

  /**
   * List the exponents in increasing prime order.
   * @param n positive integer
   * @return its prime exponents
   */
  public static int[] primeExponents(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    return Arrays.stream(fs.toZArray()).mapToInt(fs::getExponent).toArray();
  }

  /**
   * Reverse the composition.
   * @param parts composition parts
   * @return the reversed parts
   */
  public static int[] reverse(final int[] parts) {
    final int[] result = new int[parts.length];
    for (int j = 0; j < parts.length; ++j) {
      result[j] = parts[parts.length - 1 - j];
    }
    return result;
  }

  /**
   * Return the last part.
   * @param parts composition parts
   * @return the last part, or zero for the empty composition
   */
  public static int last(final int[] parts) {
    return parts.length == 0 ? 0 : parts[parts.length - 1];
  }

  /**
   * Take the least common multiple of the parts.
   * @param parts composition parts
   * @return least common multiple
   */
  public static Z lcm(final int[] parts) {
    Z result = Z.ONE;
    for (final int part : parts) {
      result = result.lcm(Z.valueOf(part));
    }
    return result;
  }

  /**
   * List the first part of each maximal run.
   * @param parts composition parts
   * @param type rule for continuing a run
   * @return the run leaders
   */
  public static int[] runLeaders(final int[] parts, final RunType type) {
    final int[] result = new int[parts.length];
    int size = 0;
    for (int j = 0; j < parts.length; ++j) {
      if (j == 0 || !type.continues(parts[j - 1], parts[j])) {
        result[size++] = parts[j];
      }
    }
    return Arrays.copyOf(result, size);
  }

  /**
   * Measure maximal runs of equal parts.
   * @param parts composition parts
   * @return their lengths
   */
  public static int[] runLengths(final int[] parts) {
    return CompositionRunFilter.measure(parts, false);
  }

  /**
   * Sum the parts within each maximal equal run.
   * @param parts composition parts
   * @return the run sums
   */
  public static int[] runSums(final int[] parts) {
    return CompositionRunFilter.measure(parts, true);
  }

  /**
   * Split at each equal pair.
   * @param parts composition parts
   * @return the lengths of maximal anti-runs
   */
  public static int[] antiRunLengths(final int[] parts) {
    final int[] lengths = new int[parts.length];
    int size = 0;
    int start = 0;
    for (int j = 1; j < parts.length; ++j) {
      if (parts[j] == parts[j - 1]) {
        lengths[size++] = j - start;
        start = j;
      }
    }
    if (parts.length > 0) {
      lengths[size++] = parts.length - start;
    }
    return Arrays.copyOf(lengths, size);
  }

  /**
   * Count distinct nonempty equal-part runs.
   * @param parts composition parts
   * @return number of distinct pairs (value, length)
   */
  public static int distinctRuns(final int[] parts) {
    final int[] lengths = runLengths(parts);
    final BitSet[] seen = new BitSet[Arrays.stream(parts).max().orElse(0) + 1];
    int start = 0;
    int count = 0;
    for (final int length : lengths) {
      final int value = parts[start];
      if (seen[value] == null) {
        seen[value] = new BitSet();
      }
      if (!seen[value].get(length)) {
        seen[value].set(length);
        ++count;
      }
      start += length;
    }
    return count;
  }

  /**
   * Count distinct nonempty constant subwords or their sums.
   * @param parts composition parts
   * @param sums identify subwords with the same sum
   * @return number of distinct subwords or sums
   */
  public static int partialRuns(final int[] parts, final boolean sums) {
    final int[] lengths = runLengths(parts);
    final Map<Integer, Integer> max = new HashMap<>();
    int start = 0;
    for (final int length : lengths) {
      max.merge(parts[start], length, Math::max);
      start += length;
    }
    if (!sums) {
      return max.values().stream().mapToInt(Integer::intValue).sum();
    }
    final BitSet totals = new BitSet();
    for (final Map.Entry<Integer, Integer> e : max.entrySet()) {
      for (int len = 1; len <= e.getValue(); ++len) {
        totals.set(e.getKey() * len);
      }
    }
    return totals.cardinality();
  }

  /**
   * Difference between the original and the run-compressed sums.
   * @param parts composition parts
   * @return the weight of the removed parts
   */
  public static int excessCompression(final int[] parts) {
    int excess = 0;
    for (int j = 1; j < parts.length; ++j) {
      if (parts[j] == parts[j - 1]) {
        excess += parts[j];
      }
    }
    return excess;
  }

  /**
   * Iterate the run-length operation to a singleton.
   * @param parts nonempty composition
   * @return number of iterations
   */
  public static int resistance(final int[] parts) {
    int[] state = parts;
    int steps = 0;
    while (state.length > 1) {
      state = runLengths(state);
      ++steps;
    }
    return steps;
  }

  /**
   * Stop the run-sum operation at the first state with no equal adjacent parts.
   * @param parts composition parts
   * @return the final composition
   */
  public static int[] condensed(final int[] parts) {
    int[] state = parts;
    while (true) {
      final int[] next = runSums(state);
      if (next.length == state.length) {
        return state;
      }
      state = next;
    }
  }

  /**
   * Count the states in the run-sum trajectory.
   * @param parts composition parts
   * @return number of states including both endpoints
   */
  public static int trajectoryLength(final int[] parts) {
    int[] state = parts;
    int length = 1;
    while (true) {
      final int[] next = runSums(state);
      if (next.length == state.length) {
        return length;
      }
      state = next;
      ++length;
    }
  }

  /**
   * Count the distinct rotations.
   * @param parts composition parts
   * @return least period, or zero for the empty composition
   */
  public static int period(final int[] parts) {
    outer:
    for (int len = 1; len <= parts.length / 2; ++len) {
      if (parts.length % len == 0) {
        for (int j = len; j < parts.length; ++j) {
          if (parts[j] != parts[j - len]) {
            continue outer;
          }
        }
        return len;
      }
    }
    return parts.length;
  }

  /**
   * Mark the positive sums of contiguous subwords.
   * @param parts composition parts
   * @return a bit for each occurring sum
   */
  public static BitSet intervalSums(final int[] parts) {
    final BitSet sums = new BitSet();
    for (int j = 0; j < parts.length; ++j) {
      int sum = 0;
      for (int k = j; k < parts.length; ++k) {
        sum += parts[k];
        sums.set(sum);
      }
    }
    return sums;
  }

  /**
   * Test if contiguous subwords have different sums.
   * @param parts composition parts
   * @param ignoreCopies allow equal subwords at different positions
   * @return true if there is no prohibited collision
   */
  public static boolean uniqueIntervals(final int[] parts, final boolean ignoreCopies) {
    final Map<Integer, int[]> seen = new HashMap<>();
    for (int j = 0; j < parts.length; ++j) {
      int sum = 0;
      for (int k = j; k < parts.length; ++k) {
        sum += parts[k];
        final int[] interval = seen.get(sum);
        if (interval == null) {
          seen.put(sum, new int[] {j, k + 1});
        } else if (!ignoreCopies || !Arrays.equals(parts, j, k + 1, parts, interval[0], interval[1])) {
          return false;
        }
      }
    }
    return true;
  }

  /**
   * Mark all sums of subsequences including the empty one.
   * @param parts composition parts
   * @return a bit for each occurring sum
   */
  public static Z subsetSums(final int[] parts) {
    Z sums = Z.ONE;
    for (final int part : parts) {
      sums = sums.or(sums.shiftLeft(part));
    }
    return sums;
  }

  /**
   * Test whether distinct subsequences have distinct sums.
   * @param parts composition parts
   * @return whether equal sums always come from equal words
   */
  public static boolean uniqueSubsequenceSums(final int[] parts) {
    Map<Integer, int[]> sums = new HashMap<>();
    sums.put(0, new int[0]);
    for (final int part : parts) {
      final Map<Integer, int[]> next = new HashMap<>(sums);
      for (final Map.Entry<Integer, int[]> entry : sums.entrySet()) {
        final int[] prefix = entry.getValue();
        final int[] word = Arrays.copyOf(prefix, prefix.length + 1);
        word[prefix.length] = part;
        // Until a collision occurs, there is only one word per sum.
        final int[] previous = next.putIfAbsent(entry.getKey() + part, word);
        if (previous != null && !Arrays.equals(previous, word)) {
          return false;
        }
      }
      sums = next;
    }
    return true;
  }

  /**
   * Count all distinct subsequences including the empty one.
   * @param parts composition parts
   * @return number of distinct subsequences
   */
  public static Z subsequences(final int[] parts) {
    final Map<Integer, Z> previous = new HashMap<>();
    Z total = Z.ONE;
    for (final int part : parts) {
      // Copies appended at the last occurrence were already counted.
      final Z old = previous.put(part, total);
      total = total.multiply2().subtract(old == null ? Z.ZERO : old);
    }
    return total;
  }

  /**
   * Count the distinct part values.
   * @param parts composition parts
   * @return the number of occurring values
   */
  public static int distinct(final int[] parts) {
    return (int) Arrays.stream(parts).distinct().count();
  }

  /**
   * Test whether no part value is repeated.
   * @param parts composition parts
   * @return whether the parts are all distinct
   */
  public static boolean allDistinct(final int[] parts) {
    return distinct(parts) == parts.length;
  }

  /**
   * Test whether all parts are equal.
   * @param parts composition parts
   * @return whether there is at most one part value
   */
  public static boolean allEqual(final int[] parts) {
    for (int j = 1; j < parts.length; ++j) {
      if (parts[j] != parts[0]) {
        return false;
      }
    }
    return true;
  }

  /**
   * Test for decreasing order.
   * @param parts composition parts
   * @param strict forbid ties
   * @return whether the parts are decreasing
   */
  public static boolean decreasing(final int[] parts, final boolean strict) {
    for (int j = 1; j < parts.length; ++j) {
      if (parts[j] > parts[j - 1] || strict && parts[j] == parts[j - 1]) {
        return false;
      }
    }
    return true;
  }

  /**
   * Check coprimality after discarding repetitions.
   * @param parts composition parts
   * @param singleton accept any singleton rather than just (1)
   * @return whether the distinct values are pairwise coprime
   */
  public static boolean coprimeDistinct(final int[] parts, final boolean singleton) {
    return CompositionStatisticFilter.pairwiseCoprime(Arrays.stream(parts).distinct().toArray(), singleton);
  }

  /**
   * Check whether every pair of positions contains noncoprime values.
   * @param parts composition parts
   * @param distinct require different values throughout
   * @return whether every pair shares a divisor greater than one
   */
  public static boolean pairwiseNoncoprime(final int[] parts, final boolean distinct) {
    if (parts.length == 1) {
      return parts[0] != 1;
    }
    for (int j = 1; j < parts.length; ++j) {
      for (int k = 0; k < j; ++k) {
        if (distinct && parts[j] == parts[k] || Functions.GCD.i(parts[j], parts[k]) == 1) {
          return false;
        }
      }
    }
    return true;
  }

  /**
   * Check if each part divides the total.
   * @param parts composition parts
   * @return whether all parts divide their sum
   */
  public static boolean partsDivideSum(final int[] parts) {
    final int sum = Arrays.stream(parts).sum();
    return Arrays.stream(parts).allMatch(v -> sum % v == 0);
  }

  /**
   * Count sequences of divisors, one from each part.
   * @param parts composition parts
   * @param distinctAdjacent require adjacent choices to differ
   * @return number of divisor choices
   */
  public static Z divisorChoices(final int[] parts, final boolean distinctAdjacent) {
    Z total = Z.ONE;
    if (!distinctAdjacent) {
      for (final int part : parts) {
        total = total.multiply(Functions.SIGMA0.z(part));
      }
      return total;
    }
    Map<Z, Z> previous = new HashMap<>();
    for (final int part : parts) {
      final Map<Z, Z> next = new HashMap<>();
      Z sum = Z.ZERO;
      for (final Z divisor : Jaguar.factor(part).divisors()) {
        final Z count = total.subtract(previous.getOrDefault(divisor, Z.ZERO));
        next.put(divisor, count);
        sum = sum.add(count);
      }
      previous = next;
      total = sum;
    }
    return total;
  }

  /**
   * Replace each part by the composition whose rank is that part.
   * @param parts composition parts
   * @return concatenation of the resulting compositions
   */
  public static int[] expandParts(final int[] parts) {
    final List<int[]> rows = new ArrayList<>();
    int size = 0;
    for (final int part : parts) {
      final int[] row = CompositionRankFilter.composition(Z.valueOf(part));
      rows.add(row);
      size += row.length;
    }
    final int[] result = new int[size];
    int pos = 0;
    for (final int[] row : rows) {
      System.arraycopy(row, 0, result, pos, row.length);
      pos += row.length;
    }
    return result;
  }

  /**
   * Apply a repeating four-sign pattern.
   * @param parts composition parts
   * @param positives mask of positive positions in a four-part block
   * @param reverse read the parts in reverse
   * @return signed sum
   */
  public static int signedSum(final int[] parts, final int positives, final boolean reverse) {
    return CompositionWordFilter.signedSum(parts, positives, reverse);
  }

  /**
   * Compute the first differences.
   * @param parts composition parts
   * @param prefixZero compare the first part to zero
   * @return the differences
   */
  public static int[] differences(final int[] parts, final boolean prefixZero) {
    final int[] result = new int[Math.max(0, parts.length - (prefixZero ? 0 : 1))];
    if (parts.length > 0) {
      if (prefixZero) {
        result[0] = parts[0];
      }
      for (int j = 1; j < parts.length; ++j) {
        result[prefixZero ? j : j - 1] = parts[j] - parts[j - 1];
      }
    }
    return result;
  }

  /**
   * Increase each first difference by one.
   * @param parts nondecreasing composition parts
   * @return the positive differences plus one
   */
  public static int[] increasedDifferences(final int[] parts) {
    final int[] result = differences(parts, false);
    for (int j = 0; j < result.length; ++j) {
      ++result[j];
    }
    return result;
  }

  /**
   * Compute the nonempty prefix sums.
   * @param parts composition parts
   * @return the prefix sums
   */
  public static int[] prefixSums(final int[] parts) {
    final int[] result = new int[parts.length];
    int sum = 0;
    for (int j = 0; j < parts.length; ++j) {
      sum += parts[j];
      result[j] = sum;
    }
    return result;
  }

  /**
   * Add up the prefix sums.
   * @param parts composition parts
   * @param adjusted subtract 1 per included part and add 1 to each prefix
   * @return the sum of the prefixes
   */
  public static long sumPrefixes(final int[] parts, final boolean adjusted) {
    long total = 0;
    int sum = adjusted ? 1 : 0;
    for (final int part : parts) {
      sum += part - (adjusted ? 1 : 0);
      total += sum;
    }
    return total;
  }

  /**
   * Count distinct permutations of the parts.
   * @param parts composition parts
   * @return multinomial coefficient of their multiplicities
   */
  public static Z permutations(final int[] parts) {
    final Map<Integer, Integer> counts = new HashMap<>();
    for (final int part : parts) {
      counts.merge(part, 1, Integer::sum);
    }
    Z product = Z.ONE;
    int remaining = parts.length;
    for (final int count : counts.values()) {
      product = product.multiply(Functions.BINOMIAL.z(remaining, count));
      remaining -= count;
    }
    return product;
  }

  /**
   * Count parts strictly greater than all their predecessors.
   * @param parts composition parts
   * @return number of records
   */
  public static int records(final int[] parts) {
    int count = 0;
    int max = 0;
    for (final int part : parts) {
      if (part > max) {
        ++count;
        max = part;
      }
    }
    return count;
  }

  /**
   * Sum every other part from the right.
   * @param parts composition parts
   * @param parity 0 to start at the last part or 1 to skip it
   * @return sum of the selected parts
   */
  public static int reverseParitySum(final int[] parts, final int parity) {
    int sum = 0;
    for (int j = parts.length - 1 - parity; j >= 0; j -= 2) {
      sum += parts[j];
    }
    return sum;
  }

  /**
   * Compare parts with their 1-based positions.
   * @param parts composition parts
   * @param comparison test on the sign of value minus position
   * @return number of parts passing the test
   */
  public static int indexComparisons(final int[] parts, final IntPredicate comparison) {
    int count = 0;
    for (int j = 0; j < parts.length; ++j) {
      if (comparison.test(Integer.compare(parts[j], j + 1))) {
        ++count;
      }
    }
    return count;
  }
}

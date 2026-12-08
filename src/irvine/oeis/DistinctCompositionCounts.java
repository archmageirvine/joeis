package irvine.oeis;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.LongFunction;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a008.A008284;
import irvine.oeis.memory.MemorySequence;

/**
 * Counts compositions obtained by ordering sets of distinct parts.
 * @author Gregory Morse
 */
public final class DistinctCompositionCounts {

  private final A008284 mPartitions = new A008284();

  /**
   * Maximum length for distinct positive parts of a given total.
   * @param n total
   * @return maximum length
   */
  public static long maxLength(final long n) {
    return (Functions.SQRT.l(Math.addExact(Math.multiplyExact(8, n), 1)) - 1) / 2;
  }

  private static long base(final long k, final long first, final long stride, final long gap) {
    return Math.addExact(Math.multiplyExact(first, k), Math.multiplyExact(stride * gap, Math.multiplyExact(k, k - 1) / 2));
  }

  private Z sets(final long n, final long k, final long first, final long stride, final long gap) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    // Subtract the least possible staircase from increasing parts.
    // The remaining weakly increasing indices are a partition with
    // at most k parts; add one to all k entries to use A008284.
    final long rest = n - base(k, first, stride, gap);
    return rest < 0 || rest % stride != 0 ? Z.ZERO : mPartitions.a(rest / stride + k, k);
  }

  /**
   * Make a sequence weighted by an exact statistic of the total and the length.
   * @param weight contribution of one set of distinct parts of given total and length
   * @return function giving the weighted counts
   */
  public Function<Long, Z> weighted(final BiFunction<Long, Long, Z> weight) {
    return n -> {
      Z sum = Z.ZERO;
      final long bound = maxLength(n);
      for (long k = 0; k <= bound; ++k) {
        final Z w = weight.apply(n, k);
        if (!w.isZero()) {
          sum = sum.add(sets(n, k, 1, 1, 1).multiply(w));
        }
      }
      return sum;
    };
  }

  /**
   * Make a sequence weighted by the length alone.
   * @param weight contribution of one set of distinct parts of given length
   * @return function giving the weighted counts
   */
  public Function<Long, Z> byLength(final LongFunction<Z> weight) {
    final Map<Long, Z> cache = new HashMap<>();
    return weighted((n, k) -> cache.computeIfAbsent(k, weight::apply));
  }

  /**
   * Count ordered distinct parts from an arithmetic progression.
   * @param first first possible part
   * @param stride difference of successive possible parts
   * @param gap minimum difference of indices of distinct parts
   * @param includeFirst whether the first possible part must occur
   * @return function giving the counts
   */
  public Function<Long, Z> arithmetic(final long first, final long stride, final long gap, final boolean includeFirst) {
    return arithmetic(first, stride, gap, includeFirst, Functions.FACTORIAL::z);
  }

  /**
   * Apply a length weight to sets of allowed distinct parts.
   * @param first first possible part
   * @param stride difference of successive possible parts
   * @param gap minimum difference of indices of distinct parts
   * @param includeFirst whether the first possible part must occur
   * @param weight contribution of a set of the given length
   * @return function giving the weighted counts
   */
  public Function<Long, Z> arithmetic(final long first, final long stride, final long gap, final boolean includeFirst,
                                      final LongFunction<Z> weight) {
    if (first < 1 || stride < 1 || gap < 1) {
      throw new IllegalArgumentException();
    }
    final long initial = includeFirst ? first : 0;
    final long smallest = includeFirst ? first + stride * gap : first;
    return n -> {
      Z sum = Z.ZERO;
      final long rest = n - initial;
      for (long k = 0; base(k, smallest, stride, gap) <= rest; ++k) {
        if ((rest - base(k, smallest, stride, gap)) % stride == 0) {
          sum = sum.add(sets(rest, k, smallest, stride, gap).multiply(weight.apply(k + (includeFirst ? 1 : 0))));
        }
      }
      return sum;
    };
  }

  /**
   * Count compositions whose smallest part is the length.
   * @param n total
   * @return the count
   */
  public Z minimumEqualsLength(final long n) {
    Z sum = Z.ZERO;
    final long bound = maxLength(n);
    for (long k = 1; k <= bound; ++k) {
      sum = sum.add(sets(n - k, k - 1, k + 1, 1, 1).multiply(Functions.FACTORIAL.z(k)));
    }
    return sum;
  }

  /**
   * Count compositions in which no part exceeds half the total.
   * @return function giving the counts
   */
  public Function<Long, Z> halfBounded() {
    final Function<Long, Z> all = arithmetic(1, 1, 1, false);
    // At most one part is larger than n/2. Remove it, then count
    // the ways to order it together with the remaining distinct set.
    final MemorySequence excess = MemorySequence.cachedSequence(new PartialSumSequence(
        new LambdaSequence(byLength(k -> Functions.FACTORIAL.z(k + 1)))));
    return n -> n == 0 ? Z.ONE : all.apply(n).subtract(excess.a((n - 1) / 2));
  }

  /**
   * Count compositions of distinct consecutive parts.
   * @param n total
   * @return the count
   */
  public static Z gapFree(final long n) {
    Z sum = Z.ZERO;
    final long bound = maxLength(n);
    for (long k = 1; k <= bound; ++k) {
      if ((n - k * (k - 1) / 2) % k == 0) {
        sum = sum.add(Functions.FACTORIAL.z(k));
      }
    }
    return sum;
  }

  /**
   * Count compositions whose range equals their length.
   * @param n total
   * @return the count
   */
  public static Z rangeEqualsLength(final long n) {
    Z sum = Z.ZERO;
    final long bound = maxLength(n);
    for (long k = 2; k <= bound; ++k) {
      // The occupied interval has k+1 positions, with one interior
      // position omitted. Its index is determined modulo k.
      final long t = Math.floorMod(k * (k + 1) / 2 - n, k);
      if (t != 0 && n - k * (k + 1) / 2 + t >= k) {
        sum = sum.add(Functions.FACTORIAL.z(k));
      }
    }
    return sum;
  }

  /**
   * Count compositions whose range is at least their length.
   * @return function giving the counts
   */
  public Function<Long, Z> rangeAtLeastLength() {
    final Function<Long, Z> all = arithmetic(1, 1, 1, false);
    return n -> n == 0 ? Z.ZERO : all.apply(n).subtract(gapFree(n));
  }

  /**
   * Total number of left-to-right maxima over the orderings of a distinct set.
   * @param k size of the set
   * @return the sum of record counts
   */
  public static Z records(final long k) {
    Z sum = Z.ZERO;
    final Z permutations = Functions.FACTORIAL.z(k);
    for (long j = 1; j <= k; ++j) {
      sum = sum.add(permutations.divide(j));
    }
    return sum;
  }
}

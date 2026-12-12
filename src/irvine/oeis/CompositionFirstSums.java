package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;

/**
 * Adjacent sums of the parts of a composition and their inverse operation.
 * @author Gregory Morse
 */
public final class CompositionFirstSums {
  private CompositionFirstSums() {
  }

  /**
   * Add neighboring parts.
   * @param parts composition parts
   * @return the adjacent sums
   */
  public static int[] firstSums(final int[] parts) {
    final int[] result = new int[Math.max(0, parts.length - 1)];
    for (int j = 0; j < result.length; ++j) {
      result[j] = parts[j] + parts[j + 1];
    }
    return result;
  }

  /**
   * Add up the first sums.
   * @param parts composition parts
   * @return total of adjacent sums
   */
  public static long sumOfFirstSums(final int[] parts) {
    long total = 0;
    for (int j = 1; j < parts.length; ++j) {
      total += parts[j - 1] + parts[j];
    }
    return total;
  }

  /**
   * Count inverse images of a nonempty list of adjacent sums.
   * @param sums adjacent sums, nonempty
   * @param minimum lower bound on each part of the preimage
   * @return number of inverse images
   */
  public static long preimages(final int[] sums, final int minimum) {
    if (sums.length == 0) {
      throw new IllegalArgumentException();
    }
    // Part j is (-1)^j times the first part, plus the alternating prefix.
    long lower = minimum;
    long upper = Long.MAX_VALUE;
    long prefix = 0;
    for (int j = 0; j < sums.length; ++j) {
      prefix = sums[j] - prefix;
      if ((j & 1) == 0) {
        upper = Math.min(upper, prefix - minimum);
      } else {
        lower = Math.max(lower, minimum - prefix);
      }
      if (lower > upper) {
        return 0;
      }
    }
    return upper - lower + 1;
  }

  /**
   * Count inverse images of the composition at a positive standard rank.
   * @param rank composition rank, positive
   * @param minimum lower bound on each part of the preimage
   * @return number of inverse images
   */
  public static Z preimages(final Z rank, final int minimum) {
    return Z.valueOf(preimages(CompositionRankFilter.composition(rank), minimum));
  }

  /**
   * Compute the partial alternating sums with initial value zero.
   * @param parts composition parts
   * @param includeZero include the zeroth sum
   * @param reverse read the parts in reverse
   * @return the partial alternating sums
   */
  public static int[] alternating(final int[] parts, final boolean includeZero, final boolean reverse) {
    final int offset = includeZero ? 1 : 0;
    final int[] result = new int[parts.length + offset];
    int sum = 0;
    for (int j = 0; j < parts.length; ++j) {
      sum = parts[reverse ? parts.length - 1 - j : j] - sum;
      result[j + offset] = sum;
    }
    return result;
  }

  /**
   * Find the least sum on a given parity of the trimmed row.
   * @param parts composition parts
   * @param parity zero for the first, third, and later sums in that parity
   * @return the minimum, or zero if there is no such sum
   */
  public static int leastByParity(final int[] parts, final int parity) {
    final int[] sums = alternating(parts, false, false);
    if (sums.length <= parity) {
      return 0;
    }
    int least = sums[parity];
    for (int j = parity + 2; j < sums.length; j += 2) {
      least = Math.min(least, sums[j]);
    }
    return least;
  }

  /**
   * Check strict distinctness of the partial alternating sums.
   * @param parts composition parts
   * @param includeZero include the zeroth sum
   * @return true if no sum is repeated
   */
  public static boolean distinctSums(final int[] parts, final boolean includeZero) {
    final Set<Integer> seen = new HashSet<>();
    for (final int value : alternating(parts, includeZero, false)) {
      if (!seen.add(value)) {
        return false;
      }
    }
    return true;
  }
}

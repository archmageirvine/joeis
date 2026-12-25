package irvine.math;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Predicate;

import irvine.math.z.Z;

/**
 * Subword operations on the canonical binary representations of nonnegative integers.
 * @author Gregory Morse
 */
public final class BinarySubwords {

  private BinarySubwords() {
  }

  /**
   * Return the distinct integers whose canonical representations occur in the word.
   * @param word binary word
   * @return the ordered set of values
   */
  public static NavigableSet<Z> values(final String word) {
    final TreeSet<Z> result = new TreeSet<>();
    for (int i = 0; i < word.length(); ++i) {
      if (word.charAt(i) == '0') {
        result.add(Z.ZERO);
      } else {
        Z value = Z.ZERO;
        for (int j = i; j < word.length(); ++j) {
          value = value.multiply2().add(word.charAt(j) - '0');
          result.add(value);
        }
      }
    }
    return result;
  }

  /**
   * Count the occurrences of each nonempty subword, with overlaps.
   * @param word binary word
   * @return the occurrence counts
   */
  public static Map<String, Integer> occurrences(final String word) {
    final Map<String, Integer> counts = new HashMap<>();
    for (int i = 0; i < word.length(); ++i) {
      for (int j = i + 1; j <= word.length(); ++j) {
        counts.merge(word.substring(i, j), 1, Integer::sum);
      }
    }
    return counts;
  }

  private static String append(final String a, final String b) {
    int overlap = Math.min(a.length(), b.length());
    while (!a.regionMatches(a.length() - overlap, b, 0, overlap)) {
      --overlap;
    }
    return a + b.substring(overlap);
  }

  /**
   * Return the smallest integer whose binary expansion contains both positive inputs.
   * @param a first input
   * @param b second input
   * @return the smallest common superword as an integer
   */
  public static Z smallestContainingBoth(final Z a, final Z b) {
    final String x = a.toString(2);
    final String y = b.toString(2);
    if (x.contains(y)) {
      return a;
    }
    if (y.contains(x)) {
      return b;
    }
    return new Z(append(x, y), 2).min(new Z(append(y, x), 2));
  }

  /**
   * Return the length of the longest common contiguous subword.
   * @param a first word
   * @param b second word
   * @return maximum length
   */
  public static int commonLength(final String a, final String b) {
    final int[] lengths = new int[b.length() + 1];
    int longest = 0;
    for (int i = 0; i < a.length(); ++i) {
      for (int j = b.length(); j > 0; --j) {
        final int length = a.charAt(i) == b.charAt(j - 1) ? lengths[j - 1] + 1 : 0;
        lengths[j] = length;
        longest = Math.max(longest, length);
      }
    }
    return longest;
  }

  /**
   * Order the positive subwords by their represented integers, greatest first.
   * @param word binary word
   * @return the ordered subwords
   */
  public static List<String> descending(final String word) {
    final List<String> result = new ArrayList<>();
    for (final Z value : values(word).descendingSet()) {
      if (!value.isZero()) {
        result.add(value.toString(2));
      }
    }
    return result;
  }

  /**
   * Find the first item of a descending list occurring in a binary word.
   * @param descending positive canonical binary subwords
   * @param word binary word
   * @return the largest common value, or zero if none
   */
  public static Z greatestCommon(final List<String> descending, final String word) {
    for (final String candidate : descending) {
      if (word.contains(candidate)) {
        return new Z(candidate, 2);
      }
    }
    return Z.ZERO;
  }

  /**
   * Count decompositions into nonempty contiguous blocks satisfying the given predicate.
   * @param word input word
   * @param allowed predicate on blocks
   * @return the count
   */
  public static Z cuts(final String word, final Predicate<String> allowed) {
    final Z[] counts = new Z[word.length() + 1];
    counts[0] = Z.ONE;
    for (int i = 1; i <= word.length(); ++i) {
      Z total = Z.ZERO;
      for (int k = 0; k < i; ++k) {
        if (allowed.test(word.substring(k, i))) {
          total = total.add(counts[k]);
        }
      }
      counts[i] = total;
    }
    return counts[word.length()];
  }

  private static Z distinctCuts(final String word, final int start, final Set<String> used) {
    if (start == word.length()) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    for (int j = start + 1; j <= word.length(); ++j) {
      final String block = word.substring(start, j);
      if (used.add(block)) {
        total = total.add(distinctCuts(word, j, used));
        used.remove(block);
      }
    }
    return total;
  }

  /**
   * Count decompositions into pairwise different nonempty blocks.
   * @param word input word
   * @return the count
   */
  public static Z distinctCuts(final String word) {
    return distinctCuts(word, 0, new HashSet<>());
  }

  /**
   * Count decompositions with no two consecutive blocks equal.
   * @param word input word
   * @return the count
   */
  public static Z unequalConsecutiveCuts(final String word) {
    final List<Map<String, Z>> ends = new ArrayList<>();
    ends.add(Collections.singletonMap("", Z.ONE));
    final Z[] counts = new Z[word.length() + 1];
    counts[0] = Z.ONE;
    for (int i = 1; i <= word.length(); ++i) {
      Z total = Z.ZERO;
      final Map<String, Z> countsByLast = new HashMap<>();
      for (int k = 0; k < i; ++k) {
        final String block = word.substring(k, i);
        final Z value = counts[k].subtract(ends.get(k).getOrDefault(block, Z.ZERO));
        countsByLast.put(block, value);
        total = total.add(value);
      }
      ends.add(countsByLast);
      counts[i] = total;
    }
    return counts[word.length()];
  }
}

package irvine.oeis;

import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

/**
 * Ranks selected by transformations of equal-part runs.
 * @author Gregory Morse
 */
public class CompositionRunFilter extends CompositionRankFilter {

  /**
   * Select ranks by the designated property of the composition runs.
   * @param offset sequence offset
   * @param predicate test on the composition
   */
  protected CompositionRunFilter(final int offset, final Predicate<int[]> predicate) {
    super(offset, predicate);
  }

  private static int end(final int[] parts, final int start) {
    int last = start + 1;
    while (last < parts.length && parts[last] == parts[start]) {
      ++last;
    }
    return last;
  }

  static int[] measure(final int[] parts, final boolean sums) {
    final int[] result = new int[parts.length];
    int pos = 0;
    for (int lo = 0; lo < parts.length;) {
      final int hi = end(parts, lo);
      result[pos++] = (hi - lo) * (sums ? parts[lo] : 1);
      lo = hi;
    }
    return Arrays.copyOf(result, pos);
  }

  /**
   * Test whether the maximal runs are all different words.
   * @param parts composition parts
   * @return whether the pair (part, run length) uniquely identifies each run
   */
  protected static boolean distinctRuns(final int[] parts) {
    final Set<Long> seen = new HashSet<>();
    for (int lo = 0; lo < parts.length;) {
      final int hi = end(parts, lo);
      if (!seen.add(((long) parts[lo] << Integer.SIZE) | (hi - lo))) {
        return false;
      }
      lo = hi;
    }
    return true;
  }

  /**
   * Compare the lengths or sums of the maximal runs.
   * @param parts composition parts
   * @param sums compare sums instead of lengths
   * @param equal require equality instead of distinctness
   * @return whether the measurements obey the specified relation
   */
  protected static boolean sameOrDistinct(final int[] parts, final boolean sums, final boolean equal) {
    final int[] values = measure(parts, sums);
    if (equal) {
      for (int j = 1; j < values.length; ++j) {
        if (values[j] != values[0]) {
          return false;
        }
      }
    } else {
      final BitSet seen = new BitSet();
      for (final int value : values) {
        if (seen.get(value)) {
          return false;
        }
        seen.set(value);
      }
    }
    return true;
  }

  /**
   * Test whether every maximal run contains at least two parts.
   * @param parts composition parts
   * @return whether no run is a singleton
   */
  protected static boolean noSingletonRuns(final int[] parts) {
    for (int lo = 0; lo < parts.length;) {
      final int hi = end(parts, lo);
      if (hi == lo + 1) {
        return false;
      }
      lo = hi;
    }
    return true;
  }

  private static boolean contains(final int[] parts, final int[] word, final boolean consecutive) {
    if (consecutive) {
      for (int j = 0; j <= parts.length - word.length; ++j) {
        if (Arrays.equals(parts, j, j + word.length, word, 0, word.length)) {
          return true;
        }
      }
      return false;
    }
    int i = 0;
    for (final int part : parts) {
      if (i < word.length && part == word[i]) {
        ++i;
      }
    }
    return i == word.length;
  }

  /**
   * Test whether the composition contains its own list of run lengths.
   * @param parts composition parts
   * @param consecutive require a consecutive subsequence
   * @param recursive repeat the test down to a singleton or the empty word
   * @return whether every required match holds
   */
  protected static boolean matchesRunLengths(final int[] parts, final boolean consecutive, final boolean recursive) {
    if (!recursive) {
      return contains(parts, measure(parts, false), consecutive);
    }
    int[] state = parts;
    while (state.length > 1) {
      final int[] next = measure(state, false);
      if (next.length == state.length || !contains(state, next, consecutive)) {
        return false;
      }
      state = next;
    }
    return true;
  }

  /**
   * Test whether iterated run-sums reach a singleton.
   * @param parts composition parts
   * @return whether the trajectory ends in a singleton
   */
  protected static boolean singleRunSum(final int[] parts) {
    int[] state = parts;
    while (state.length > 1) {
      final int[] next = measure(state, true);
      if (next.length == state.length) {
        return false;
      }
      state = next;
    }
    return state.length == 1;
  }

  /**
   * Test whether distinct constant subwords have distinct sums.
   * @param parts composition parts
   * @return whether the sums uniquely identify the partial runs
   */
  protected static boolean rucksack(final int[] parts) {
    final Map<Integer, Integer> max = new HashMap<>();
    for (int lo = 0; lo < parts.length;) {
      final int hi = end(parts, lo);
      max.merge(parts[lo], hi - lo, Math::max);
      lo = hi;
    }
    final BitSet seen = new BitSet();
    for (final Map.Entry<Integer, Integer> entry : max.entrySet()) {
      final int value = entry.getKey();
      for (int len = 1; len <= entry.getValue(); ++len) {
        final int sum = len * value;
        if (seen.get(sum)) {
          return false;
        }
        seen.set(sum);
      }
    }
    return true;
  }

  /**
   * Test whether partial constant runs can be merged to leave one part.
   * @param parts composition parts
   * @return whether some sequence of collapses succeeds
   */
  protected static boolean collapsible(final int[] parts) {
    return collapsible(parts, new HashSet<>());
  }

  private static boolean collapsible(final int[] parts, final Set<String> failed) {
    if (parts.length == 1) {
      return true;
    }
    final String key = Arrays.toString(parts);
    if (!failed.add(key)) {
      return false;
    }
    for (int lo = 0; lo + 1 < parts.length; ++lo) {
      final int hi = end(parts, lo);
      for (int stop = lo + 2; stop <= hi; ++stop) {
        final int[] next = Arrays.copyOf(parts, parts.length - stop + lo + 1);
        next[lo] = (stop - lo) * parts[lo];
        System.arraycopy(parts, stop, next, lo + 1, parts.length - stop);
        if (collapsible(next, failed)) {
          return true;
        }
      }
    }
    return false;
  }
}

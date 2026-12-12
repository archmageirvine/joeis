package irvine.oeis;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;

/**
 * Normal patterns of subsequences of a composition.
 * @author Gregory Morse
 */
public final class CompositionPatternCounts {
  private CompositionPatternCounts() {
  }

  private static Z normalize(final int[] parts, final int length) {
    final int[] levels = Arrays.copyOf(parts, length);
    Arrays.sort(levels);
    int distinct = 0;
    for (final int value : levels) {
      if (distinct == 0 || value != levels[distinct - 1]) {
        levels[distinct++] = value;
      }
    }
    final int[] pattern = new int[length];
    for (int j = 0; j < length; ++j) {
      pattern[j] = 1 + Arrays.binarySearch(levels, 0, distinct, parts[j]);
    }
    return CompositionParts.rank(pattern);
  }

  private static void subsequences(final int[] parts, final int start, final int[] buffer,
                                   final int used, final Set<Z> patterns) {
    for (int j = start; j < parts.length; ++j) {
      buffer[used] = parts[j];
      patterns.add(normalize(buffer, used + 1));
      subsequences(parts, j + 1, buffer, used + 1, patterns);
    }
  }

  private static Set<Z> patterns(final int[] parts, final boolean contiguous) {
    final Set<Z> patterns = new HashSet<>();
    patterns.add(Z.ZERO);
    final int[] buffer = new int[parts.length];
    if (contiguous) {
      for (int len = 1; len <= parts.length; ++len) {
        for (int start = 0; start + len <= parts.length; ++start) {
          System.arraycopy(parts, start, buffer, 0, len);
          patterns.add(normalize(buffer, len));
        }
      }
    } else {
      subsequences(parts, 0, buffer, 0, patterns);
    }
    return patterns;
  }

  /**
   * Count distinct normal patterns, including the empty pattern.
   * @param parts composition parts
   * @param contiguous require a contiguous occurrence
   * @return the number of patterns
   */
  public static int matched(final int[] parts, final boolean contiguous) {
    return patterns(parts, contiguous).size();
  }

  private static boolean allDeletionsMatched(final int[] candidate, final Set<Z> matched) {
    final int[] deletion = new int[candidate.length - 1];
    for (int drop = 0; drop < candidate.length; ++drop) {
      System.arraycopy(candidate, 0, deletion, 0, drop);
      System.arraycopy(candidate, drop + 1, deletion, drop, candidate.length - drop - 1);
      if (!matched.contains(normalize(deletion, deletion.length))) {
        return false;
      }
    }
    return true;
  }

  private static int[] insert(final int[] word, final int at, final int value, final boolean fresh) {
    final int[] result = new int[word.length + 1];
    result[at] = value;
    for (int j = 0; j < word.length; ++j) {
      result[j < at ? j : j + 1] = fresh && word[j] >= value ? word[j] + 1 : word[j];
    }
    return result;
  }

  /**
   * Count the minimal avoided normal patterns.
   * @param parts composition parts
   * @return the size of the avoidance basis
   */
  public static int basis(final int[] parts) {
    final Set<Z> matched = patterns(parts, false);
    final Set<Z> seen = new HashSet<>(matched);
    int count = 0;
    for (final Z rank : matched) {
      final int[] word = CompositionRankFilter.composition(rank);
      final int alphabet = Arrays.stream(word).max().orElse(0);
      // Each minimal avoided word extends a matched word by one letter.
      for (int at = 0; at <= word.length; ++at) {
        for (int val = 1; val <= alphabet + 1; ++val) {
          final int[] fresh = insert(word, at, val, true);
          if (seen.add(CompositionParts.rank(fresh)) && allDeletionsMatched(fresh, matched)) {
            ++count;
          }
          if (val <= alphabet) {
            final int[] tied = insert(word, at, val, false);
            if (seen.add(CompositionParts.rank(tied)) && allDeletionsMatched(tied, matched)) {
              ++count;
            }
          }
        }
      }
    }
    return count;
  }
}

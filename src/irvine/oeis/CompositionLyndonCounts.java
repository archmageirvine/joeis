package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Lyndon and co-Lyndon factorizations of a composition word.
 * @author Gregory Morse
 */
public final class CompositionLyndonCounts {
  private CompositionLyndonCounts() {
  }

  private static Map<Z, Integer> factors(final int[] word, final boolean dual) {
    final int direction = dual ? -1 : 1;
    final Map<Z, Integer> result = new HashMap<>();
    // Duval's factorization with either orientation of the alphabet.
    for (int i = 0; i < word.length;) {
      int j = i + 1;
      int k = i;
      while (j < word.length && direction * Integer.compare(word[k], word[j]) <= 0) {
        k = word[k] == word[j] ? k + 1 : i;
        ++j;
      }
      final int len = j - k;
      final Z rank = CompositionParts.rank(Arrays.copyOfRange(word, i, i + len));
      while (i <= k) {
        result.merge(rank, 1, Integer::sum);
        i += len;
      }
    }
    return result;
  }

  /**
   * Count factors in the unique factorization into primitive words.
   * @param parts composition parts
   * @param dual co-Lyndon rather than Lyndon
   * @return the number of primitive factors, with repetitions
   */
  public static int length(final int[] parts, final boolean dual) {
    return factors(parts, dual).values().stream().mapToInt(Integer::intValue).sum();
  }

  private static boolean divides(final int part, final int target, final int[] bases) {
    int p = part;
    int t = target;
    for (final int base : bases) {
      if (p % base > t % base) {
        return false;
      }
      p /= base;
      t /= base;
    }
    return true;
  }

  /**
   * Count shuffle-extremal factorizations into arbitrary nonempty words.
   * @param parts composition parts
   * @param dual lexicographically minimal rather than maximal shuffle
   * @return the number of multisets of factors
   */
  public static Z factorizations(final int[] parts, final boolean dual) {
    final int[] bases = factors(parts, dual).values().stream().mapToInt(v -> v + 1).toArray();
    int size = 1;
    for (final int base : bases) {
      size = Math.multiplyExact(size, base);
    }
    final Z[] counts = new Z[size];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    // A word in a factorization is a nonempty multiset of primitive factors.
    for (int part = 1; part < size; ++part) {
      for (int target = part; target < size; ++target) {
        if (divides(part, target, bases)) {
          counts[target] = counts[target].add(counts[target - part]);
        }
      }
    }
    return counts[size - 1];
  }
}

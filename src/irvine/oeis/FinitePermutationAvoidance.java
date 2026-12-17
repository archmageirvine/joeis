package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Finite permutation classes avoiding both monotone patterns and a third pattern.
 * @author Gregory Morse
 */
public final class FinitePermutationAvoidance {

  private FinitePermutationAvoidance() { }

  // Insert the new maximum. Any new occurrence must use that position.
  private static boolean occurs(final int[] p, final int[] pattern, final int[] selected, final int j, final int start) {
    if (j == pattern.length) {
      return true;
    }
    for (int i = start; i <= p.length - pattern.length + j; ++i) {
      if ((pattern[j] == pattern.length - 1) != (p[i] == p.length - 1)) {
        continue;
      }
      int k = 0;
      while (k < j && (selected[k] < p[i]) == (pattern[k] < pattern[j])) {
        ++k;
      }
      if (k == j) {
        selected[j] = p[i];
        if (occurs(p, pattern, selected, j + 1, i + 1)) {
          return true;
        }
      }
    }
    return false;
  }

  /**
   * Count avoiders through the last nonempty level.
   * @param extra additional forbidden pattern
   * @return counts starting with the empty permutation
   */
  public static List<Z> count(final String extra) {
    final int[][] patterns = {PermutationPatternDiagram.ranks("4321"), PermutationPatternDiagram.ranks(extra), PermutationPatternDiagram.ranks("1234")};
    final List<Z> counts = new ArrayList<>();
    List<int[]> level = new ArrayList<>();
    level.add(new int[0]);
    final int[] selected = new int[Math.max(extra.length(), 4)];
    // Avoiding both monotone patterns of length four forces length at most nine.
    while (!level.isEmpty()) {
      counts.add(Z.valueOf(level.size()));
      final List<int[]> next = new ArrayList<>();
      for (final int[] p : level) {
        for (int j = 0; j <= p.length; ++j) {
          final int[] child = new int[p.length + 1];
          System.arraycopy(p, 0, child, 0, j);
          child[j] = p.length;
          System.arraycopy(p, j, child, j + 1, p.length - j);
          boolean ok = true;
          for (final int[] pattern : patterns) {
            if (occurs(child, pattern, selected, 0, 0)) {
              ok = false;
              break;
            }
          }
          if (ok) {
            next.add(child);
          }
        }
      }
      level = next;
    }
    return counts;
  }
}

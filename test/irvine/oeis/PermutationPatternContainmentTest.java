package irvine.oeis;

import irvine.math.z.Z;
import irvine.util.Permutation;
import junit.framework.TestCase;

/**
 * Tests classical-pattern containment against literal subsequences.
 * @author Gregory Morse
 */
public class PermutationPatternContainmentTest extends TestCase {

  private static boolean occurs(final int[] permutation, final int[] pattern, final int[] chosen, final int used, final int start) {
    if (used == pattern.length) {
      return true;
    }
    for (int j = start; j <= permutation.length - (pattern.length - used); ++j) {
      boolean matches = true;
      for (int k = 0; k < used; ++k) {
        if ((permutation[j] < chosen[k]) != (pattern[used] < pattern[k])) {
          matches = false;
          break;
        }
      }
      if (matches) {
        chosen[used] = permutation[j];
        if (occurs(permutation, pattern, chosen, used + 1, j + 1)) {
          return true;
        }
      }
    }
    return false;
  }

  private static long literal(final int n, final int[] pattern) {
    final Permutation permutations = new Permutation(n);
    final int[] chosen = new int[pattern.length];
    long count = 0;
    int[] permutation;
    while ((permutation = permutations.next()) != null) {
      if (occurs(permutation, pattern, chosen, 0, 0)) {
        ++count;
      }
    }
    return count;
  }

  public void testAllShortPatterns() {
    for (int length = 1; length <= 4; ++length) {
      final Permutation patterns = new Permutation(length);
      int[] pattern;
      while ((pattern = patterns.next()) != null) {
        final StringBuilder code = new StringBuilder();
        for (final int rank : pattern) {
          code.append(rank + 1);
        }
        final PermutationPatternContainment seq = new PermutationPatternContainment(code.toString());
        assertEquals(length, seq.getOffset());
        for (int n = length; n <= 7; ++n) {
          assertEquals(code.toString(), Z.valueOf(literal(n, pattern)), seq.next());
        }
      }
    }
  }

  public void testLongerPatterns() {
    for (final String code : new String[] {"41235", "125634", "3124675"}) {
      final int[] pattern = code.chars().map(k -> k - '1').toArray();
      final PermutationPatternContainment seq = new PermutationPatternContainment(code);
      for (int n = pattern.length; n <= 8; ++n) {
        assertEquals(code, Z.valueOf(literal(n, pattern)), seq.next());
      }
    }
  }
}

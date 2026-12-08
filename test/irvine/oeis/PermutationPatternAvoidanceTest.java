package irvine.oeis;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.a113.A113226;
import irvine.oeis.a113.A113227;
import irvine.oeis.a137.A137533;
import irvine.oeis.a200.A200404;
import irvine.util.Permutation;
import junit.framework.TestCase;

/**
 * Tests generalized pattern counts by literal choices of positions.
 * @author Gregory Morse
 */
public class PermutationPatternAvoidanceTest extends TestCase {

  private static void occurrences(final int[] word, final String pattern, final int adjacent, final int masks,
                                  final int[] positions, final int index, final int start, final Set<Integer> result) {
    final int omitted = masks >>> 16;
    final int visible = masks & 65535;
    if (index == pattern.length()) {
      int code = 0;
      for (int j = 0; j < positions.length; ++j) {
        if (positions[j] >= 0) {
          for (int i = 0; i < j; ++i) {
            if (positions[i] >= 0 && (word[positions[i]] < word[positions[j]]) != (pattern.charAt(i) < pattern.charAt(j))) {
              return;
            }
          }
          if ((visible & (1 << j)) == 0) {
            code |= 1 << positions[j];
          }
        }
      }
      result.add(code);
    } else if ((omitted & (1 << index)) != 0) {
      positions[index] = -1;
      occurrences(word, pattern, adjacent, masks, positions, index + 1, start, result);
    } else {
      final int end = index > 0 && (adjacent & (1 << (index - 1))) != 0 ? Math.min(start + 1, word.length) : word.length;
      for (int k = start; k < end; ++k) {
        positions[index] = k;
        occurrences(word, pattern, adjacent, masks, positions, index + 1, k + 1, result);
      }
    }
  }

  private static long literal(final int n, final String pattern, final int adjacent, final int barred) {
    final Permutation permutations = new Permutation(n);
    final int[] positions = new int[pattern.length()];
    int[] word;
    long count = 0;
    while ((word = permutations.next()) != null) {
      final Set<Integer> visible = new HashSet<>();
      occurrences(word, pattern, adjacent, (barred << 16) | barred, positions, 0, 0, visible);
      if (barred == 0) {
        if (visible.isEmpty()) {
          ++count;
        }
      } else {
        Arrays.fill(positions, -1);
        final Set<Integer> extended = new HashSet<>();
        occurrences(word, pattern, 0, barred, positions, 0, 0, extended);
        if (extended.containsAll(visible)) {
          ++count;
        }
      }
    }
    return count;
  }

  private static void check(final Sequence seq, final String pattern, final int adjacent, final int barred) {
    for (int n = 0; n <= 7; ++n) {
      assertEquals(pattern + " at n=" + n, Z.valueOf(literal(n, pattern, adjacent, barred)), seq.next());
    }
  }

  public void testAdjacency() {
    check(new PermutationPatternAvoidance(0, "1234", 5, 0), "1234", 5, 0);
    check(new PermutationPatternAvoidance(0, "1243", 3, 0), "1243", 3, 0);
    check(new A113226(), "1234", 5, 0);
    check(new A113227(), "1234", 2, 0);
    final A200404 a200404 = new A200404();
    for (int n = 1; n <= 7; ++n) {
      assertEquals(Z.valueOf(literal(n, "1432", 3, 0)), a200404.next());
    }
  }

  public void testBarred() {
    check(new PermutationPatternAvoidance(0, "35241", 0, 8), "35241", 0, 8);
    check(new PermutationPatternAvoidance(0, "51243", 0, 6), "51243", 0, 6);
    check(new A137533(), "1432", 0, 1);
  }

  public void testPrefixSchemes() {
    check(new BarredPatternPrefixSequence(BarredPatternPrefixSequence.Scheme.BARRED_25134), "25134", 0, 4);
    check(new BarredPatternPrefixSequence(BarredPatternPrefixSequence.Scheme.BARRED_51243), "51243", 0, 6);
    check(new BarredPatternPrefixSequence(BarredPatternPrefixSequence.Scheme.BARRED_31542), "31542", 0, 12);
    check(new BarredPatternPrefixSequence(BarredPatternPrefixSequence.Scheme.BARRED_54132), "54132", 0, 3);
  }
}

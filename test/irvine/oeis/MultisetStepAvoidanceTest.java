package irvine.oeis;

import irvine.math.z.Z;
import irvine.util.Permutation;
import junit.framework.TestCase;

/**
 * Tests adjacent up/down avoidance against literal multiset permutations.
 * @author Gregory Morse
 */
public class MultisetStepAvoidanceTest extends TestCase {

  private static long literal(final int n, final int copies, final String pattern) {
    final int[] values = new int[n * copies];
    for (int j = 0; j < values.length; ++j) {
      values[j] = j / copies;
    }
    final Permutation words = new Permutation(values);
    final char[] steps = new char[Math.max(0, values.length - 1)];
    long count = 0;
    int[] w;
    while ((w = words.next()) != null) {
      for (int j = 0; j < steps.length; ++j) {
        steps[j] = w[j] < w[j + 1] ? '+' : w[j] == w[j + 1] ? '0' : '-';
      }
      if (!new String(steps).contains(pattern)) {
        ++count;
      }
    }
    return count;
  }

  public void testAllShortPatterns() {
    for (int copies = 1; copies <= 4; ++copies) {
      for (int length = 1; length <= 4; ++length) {
        for (int mask = 0; mask < 1 << length; ++mask) {
          final StringBuilder pattern = new StringBuilder();
          for (int k = 0; k < length; ++k) {
            pattern.append((mask & (1 << k)) != 0 ? '+' : '-');
          }
          final String steps = pattern.toString();
          final MultisetStepAvoidance seq = new MultisetStepAvoidance(0, copies, steps);
          for (int n = 0; n <= (copies <= 2 ? 4 : 3); ++n) {
            assertEquals(steps, Z.valueOf(literal(n, copies, steps)), seq.next());
          }
        }
      }
    }
  }

  public void testLongerClusters() {
    for (final String steps : new String[] {"+++++", "------"}) {
      final int n = steps.length() + 1;
      final MultisetStepAvoidance seq = new MultisetStepAvoidance(n, 1, steps);
      assertEquals(n, seq.getOffset());
      assertEquals(steps, Z.valueOf(literal(n, 1, steps)), seq.next());
      assertEquals(steps, Z.valueOf(literal(n + 1, 1, steps)), seq.next());
    }
    for (final String steps : new String[] {"+---+", "+-+-+"}) {
      final MultisetStepAvoidance seq = new MultisetStepAvoidance(5, 2, steps);
      assertEquals(steps, Z.valueOf(literal(5, 2, steps)), seq.next());
    }
  }
}

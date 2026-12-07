package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.RestrictedGrowthWordSequence.Rule;
import junit.framework.TestCase;

/**
 * Tests the transfers against literal restricted-growth word enumeration.
 * @author Gregory Morse
 */
public class RestrictedGrowthWordTest extends TestCase {

  private static int enumerate(final int[] word, final int pos, final int used, final Rule rule, final int k) {
    if (pos == word.length) {
      if (rule == Rule.MINIMUM_RUN) {
        int run = 1;
        for (int j = 1; j < word.length; ++j) {
          if (word[j] == word[j - 1]) {
            ++run;
          } else {
            if (run < k) {
              return 0;
            }
            run = 1;
          }
        }
        return run >= k ? 1 : 0;
      }
      for (int j = 2; j < word.length; ++j) {
        final int a = word[j - 2];
        final int b = word[j - 1];
        final int c = word[j];
        if (rule == Rule.NO_EQUAL_TRIPLE && a == b && b == c
          || rule == Rule.NO_DISTINCT_TRIPLE && a != b && b != c && a != c) {
          return 0;
        }
      }
      return used >= (rule == Rule.UNRESTRICTED ? k : k + 2) ? 1 : 0;
    }
    int total = 0;
    for (int label = 0; label <= used; ++label) {
      word[pos] = label;
      total += enumerate(word, pos + 1, Math.max(used, label + 1), rule, k);
    }
    return total;
  }

  public void testColumns() {
    for (final Rule rule : Rule.values()) {
      for (int k = 1; k <= 3; ++k) {
        final Sequence seq = new RestrictedGrowthWordSequence(rule, k);
        for (int n = 1; n <= 3; ++n) {
          final int shift;
          switch (rule) {
            case UNRESTRICTED:
              shift = k - 1;
              break;
            case MINIMUM_RUN:
              shift = 2 * k - 2;
              break;
            case NO_EQUAL_TRIPLE:
              shift = k + 1;
              break;
            default:
              shift = 2 * k + 1;
              break;
          }
          assertEquals(Z.valueOf(enumerate(new int[n + shift], 0, 0, rule, k)), seq.next());
        }
      }
    }
  }

  public void testOrder() {
    final Sequence seq = new RestrictedGrowthWordSequence(Rule.NO_DISTINCT_TRIPLE, 0);
    for (final long expected : new long[] {1, 1, 5, 1, 7, 19}) {
      assertEquals(Z.valueOf(expected), seq.next());
    }
  }
}

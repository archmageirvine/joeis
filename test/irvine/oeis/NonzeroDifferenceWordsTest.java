package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.NonzeroDifferenceWords.Rule;
import junit.framework.TestCase;

/**
 * Check the transfer against literal finite differences of small words.
 * @author Gregory Morse
 */
public class NonzeroDifferenceWordsTest extends TestCase {

  private long brute(final int[] word, final int i, final int sum, final int bound, final Rule rule) {
    if (i < word.length) {
      long total = 0;
      for (int d = -bound; d <= bound; ++d) {
        word[i] = d;
        total += brute(word, i + 1, sum + d, bound, rule);
      }
      return total;
    }
    if (sum != 0) {
      return 0;
    }
    final int[] differences = word.clone();
    for (int k = 1; k <= 3; ++k) {
      for (int j = 0; j < word.length - k; ++j) {
        differences[j] = differences[j + 1] - differences[j];
        if (differences[j] == 0 && (k == 2 || k == 1 && rule == Rule.FIRST_SECOND || k == 3 && rule == Rule.SECOND_THIRD)) {
          return 0;
        }
      }
    }
    return 1;
  }

  public void testSmallCounts() {
    for (final Rule rule : Rule.values()) {
      final NonzeroDifferenceWords array = new NonzeroDifferenceWords(rule);
      for (int k = 1; k <= 3; ++k) {
        for (int n = 1; n <= 4; ++n) {
          final int length = n + (rule == Rule.SECOND_THIRD ? 3 : 2);
          assertEquals(Z.valueOf(brute(new int[length], 0, 0, k, rule)), array.matrixElement(n, k));
        }
      }
    }
  }
}

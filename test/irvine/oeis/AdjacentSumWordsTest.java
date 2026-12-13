package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check the adjacent-sum transfer by brute force and the polynomial beyond its construction data.
 * @author Gregory Morse
 */
public class AdjacentSumWordsTest extends TestCase {

  private long brute(final int[] word, final int at, final int count, final int bound, final boolean triples) {
    if (at == word.length) {
      return count == 0 ? 1 : 0;
    }
    long total = 0;
    for (int v = -bound; v <= bound; ++v) {
      if ((at < 1 || v + word[at - 1] != 0) && (!triples || at < 2 || v + word[at - 1] + word[at - 2] != 0)) {
        word[at] = v;
        total += brute(word, at + 1, count + v, bound, triples);
      }
    }
    return total;
  }

  public void testTransfer() {
    for (final boolean triples : new boolean[] {false, true}) {
      final AdjacentSumWords array = new AdjacentSumWords(triples);
      for (int k = 0; k <= 3; ++k) {
        for (int n = 1; n <= 6; ++n) {
          assertEquals(Z.valueOf(brute(new int[n], 0, 0, k, triples)), array.wordCount(n, k));
        }
      }
    }
  }

  public void testPolynomialBeyondConstruction() {
    for (final boolean triples : new boolean[] {false, true}) {
      final AdjacentSumWords array = new AdjacentSumWords(triples);
      for (int n = 4; n <= 10; ++n) {
        final Sequence fixed = new AdjacentSumWords.FixedLength(n, triples);
        for (int k = 1; k <= n + 4; ++k) {
          assertEquals(array.wordCount(n, k), fixed.next());
        }
      }
    }
  }
}

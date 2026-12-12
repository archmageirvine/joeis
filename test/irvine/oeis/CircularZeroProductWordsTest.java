package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check the circular transfer against literal small words and the short-word solver.
 * @author Gregory Morse
 */
public class CircularZeroProductWordsTest extends TestCase {

  private long brute(final int[] word, final int i, final int bound, final int sum, final int product) {
    if (i == word.length) {
      return sum == 0 && product + word[i - 1] * word[0] == 0 ? 1 : 0;
    }
    long count = 0;
    for (int v = -bound; v <= bound; ++v) {
      word[i] = v;
      count += brute(word, i + 1, bound, sum + v, product + (i == 0 ? 0 : v * word[i - 1]));
    }
    return count;
  }

  public void testSmallCounts() {
    final CircularZeroProductWords array = new CircularZeroProductWords();
    for (int n = 1; n <= 6; ++n) {
      for (int k = 0; k <= 2; ++k) {
        assertEquals(Z.valueOf(brute(new int[n + 2], 0, k, 0, 0)), array.matrixElement(n, k));
      }
    }
  }

  public void testShortBoundary() {
    final CircularZeroProductWords array = new CircularZeroProductWords();
    for (int n = 5; n <= 8; ++n) {
      final Sequence direct = new ShortCircularZeroProductWords(n);
      for (int k = 1; k <= 9; ++k) {
        assertEquals(direct.next(), array.matrixElement(n - 2, k));
      }
    }
  }
}

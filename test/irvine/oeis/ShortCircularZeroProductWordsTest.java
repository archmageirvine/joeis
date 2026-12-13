package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the alternating-letter elimination with all short circular words.
 * @author Gregory Morse
 */
public class ShortCircularZeroProductWordsTest extends TestCase {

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

  public void testShortWords() {
    for (int n = 5; n <= 9; ++n) {
      final Sequence seq = new ShortCircularZeroProductWords(n);
      for (int k = 1; k <= 3; ++k) {
        assertEquals(Z.valueOf(brute(new int[n], 0, k, 0, 0)), seq.next());
      }
    }
  }
}

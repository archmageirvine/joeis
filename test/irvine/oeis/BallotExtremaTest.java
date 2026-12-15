package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the ballot word statistics by enumerating the words.
 * @author Gregory Morse
 */
public class BallotExtremaTest extends TestCase {

  private void enumerate(final int[] word, final int pos, final int[] up, final int[] down) {
    if (pos == word.length) {
      int rise = 0;
      int fall = 0;
      for (int i = 1; i < pos; ++i) {
        rise = Math.max(rise, word[i] - word[i - 1]);
        fall = Math.max(fall, word[i - 1] - word[i]);
      }
      ++up[rise];
      ++down[fall];
    } else {
      for (int j = 0; j <= pos; ++j) {
        int balance = 0;
        for (int i = 0; i < pos; ++i) {
          balance += word[i] == j - 1 ? 1 : word[i] == j ? -1 : 0;
        }
        if (j == 0 || balance > 0) {
          word[pos] = j;
          enumerate(word, pos + 1, up, down);
        }
      }
    }
  }

  public void testTriangles() {
    final Sequence ascent = new BallotExtrema(0, true, -1);
    final Sequence descent = new BallotExtrema(0, false, -1);
    for (int n = 0; n <= 9; ++n) {
      final int[] up = new int[n + 1];
      final int[] down = new int[n + 1];
      enumerate(new int[n], 0, up, down);
      for (int k = 0; k <= n; ++k) {
        assertEquals(Z.valueOf(up[k]), ascent.next());
        assertEquals(Z.valueOf(down[k]), descent.next());
      }
    }
  }
}

package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.BalancedAlphabetWords.Mode;
import junit.framework.TestCase;

/**
 * Tests for balanced words over path and cycle alphabets.
 * @author Gregory Morse
 */
public class BalancedAlphabetWordsTest extends TestCase {

  private long brute(final int[] left, final int at, final int remaining, final Mode mode) {
    if (remaining == 0) {
      return 1;
    }
    long count = 0;
    for (int v = 0; v < left.length; ++v) {
      final int d = Math.abs(v - at);
      if (left[v] > 0 && (d == 1 || d == 0 && mode != Mode.RISING || d > 0 && d == left.length - 1 && mode != Mode.PATH)) {
        --left[v];
        count += brute(left, v, remaining - 1, mode);
        ++left[v];
      }
    }
    return count;
  }

  public void testWords() {
    for (final Mode mode : Mode.values()) {
      for (int k = 1; k <= 5; ++k) {
        assertEquals(Z.ONE, BalancedAlphabetWords.count(0, k, mode));
        for (int n = 1; n <= (k == 5 ? 2 : 3); ++n) {
          final int[] left = new int[k];
          Arrays.fill(left, n);
          --left[0];
          final int first = mode == Mode.RISING && k > 1 ? 1 : 0;
          if (first != 0) {
            --left[1];
          }
          assertEquals(Z.valueOf(brute(left, first, n * k - first - 1, mode)), BalancedAlphabetWords.count(n, k, mode));
        }
      }
    }
  }
}

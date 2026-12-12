package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Exhaustive checks of the word-run counts on small alphabets.
 * @author Gregory Morse
 */
public class WordRunCountsTest extends TestCase {

  private static int[] runs(final int word, final int n, final int q, final boolean zeroOnly) {
    int rest = word;
    int previous = -1;
    int length = 0;
    int shortest = n + 1;
    int longest = 0;
    for (int j = 0; j <= n; ++j) {
      final int digit = j < n ? rest % q : -2;
      rest /= q;
      if (digit != previous) {
        if (length > 0 && (!zeroOnly || previous == 0)) {
          shortest = Math.min(shortest, length);
          longest = Math.max(longest, length);
        }
        length = 0;
        previous = digit;
      }
      ++length;
    }
    return new int[] {longest == 0 ? 0 : shortest, longest};
  }

  public void testZeroRuns() {
    for (int q = 2; q <= 3; ++q) {
      final WordRunCounts counts = new WordRunCounts(q);
      for (int n = 0, words = 1; n <= 7; ++n, words *= q) {
        final int[] shortest = new int[n + 1];
        final int[] longest = new int[n + 1];
        for (int word = 0; word < words; ++word) {
          final int[] stats = runs(word, n, q, true);
          ++shortest[stats[0]];
          ++longest[stats[1]];
        }
        int atMost = 0;
        int atLeast = words - shortest[0];
        for (int k = 0; k <= n; ++k) {
          atMost += longest[k];
          assertEquals(Z.valueOf(atMost), counts.longestAtMost(n, k));
          if (k > 0) {
            assertEquals(Z.valueOf(atLeast), counts.shortestAtLeast(n, k));
            atLeast -= shortest[k];
          }
        }
      }
    }
  }

  public void testMinimum() {
    for (int n = 1; n <= 5; ++n) {
      final int[] minimum = new int[n + 1];
      final int words = (int) Math.pow(n, n);
      for (int word = 0; word < words; ++word) {
        ++minimum[runs(word, n, n, false)[0]];
      }
      for (int k = n, total = 0; k >= 1; --k) {
        total += minimum[k];
        assertEquals(Z.valueOf(total), WordRunCounts.minimum(n, k));
      }
    }
  }

  public void testBalanced() {
    for (int n = 1; n <= 6; ++n) {
      final int[] shortest = new int[n + 1];
      final int[] longest = new int[n + 1];
      int words = 0;
      for (int word = 0; word < 1 << (2 * n); ++word) {
        if (Integer.bitCount(word) == n) {
          final int[] stats = runs(word, 2 * n, 2, false);
          ++shortest[stats[0]];
          ++longest[stats[1]];
          ++words;
        }
      }
      int atLeast = words;
      int atMost = 0;
      for (int k = 1; k <= n; ++k) {
        atMost += longest[k];
        assertEquals(Z.valueOf(atLeast), WordRunCounts.balanced(n, k, true));
        assertEquals(Z.valueOf(atMost), WordRunCounts.balanced(n, k, false));
        atLeast -= shortest[k];
      }
    }
  }
}

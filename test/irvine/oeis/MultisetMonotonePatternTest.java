package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check the tableau transfer by enumerating short multiset words.
 * @author Gregory Morse
 */
public class MultisetMonotonePatternTest extends TestCase {

  private static long enumerate(final int[] remaining, final int[] word, final int pos, final int goal) {
    if (pos == word.length) {
      final int[] length = new int[word.length];
      for (int i = 0; i < word.length; ++i) {
        length[i] = 1;
        for (int j = 0; j < i; ++j) {
          if (word[j] < word[i]) {
            length[i] = Math.max(length[i], length[j] + 1);
          }
        }
        if (length[i] >= goal) {
          return 0;
        }
      }
      return 1;
    }
    long count = 0;
    for (int k = 0; k < remaining.length; ++k) {
      if (remaining[k] > 0) {
        word[pos] = k;
        --remaining[k];
        count += enumerate(remaining, word, pos + 1, goal);
        ++remaining[k];
      }
    }
    return count;
  }

  public void testTransfers() {
    for (int copies = 1; copies <= 3; ++copies) {
      for (int avoided = 2; avoided <= 5; ++avoided) {
        final MultisetMonotonePattern seq = new MultisetMonotonePattern(copies, avoided);
        final int max = copies == 1 ? 5 : copies == 2 ? 4 : 3;
        for (int n = 0; n <= max; ++n) {
          final int[] remaining = new int[n];
          Arrays.fill(remaining, copies);
          assertEquals(Z.valueOf(enumerate(remaining, new int[n * copies], 0, avoided)), seq.next());
        }
      }
    }
  }
}

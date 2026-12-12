package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check the relabeling quotient against canonical words.
 * @author Gregory Morse
 */
public class SeparatedMultisetWordsTest extends TestCase {

  private static long literal(final int[] word, final int position, final int used, final int[] remaining, final int d) {
    if (position == word.length) {
      return 1;
    }
    long count = 0;
    for (int c = 0; c <= used && c < remaining.length; ++c) {
      if (remaining[c] == 0) {
        continue;
      }
      boolean allowed = true;
      for (int j = Math.max(0, position - d); j < position; ++j) {
        allowed &= word[j] != c;
      }
      if (allowed) {
        --remaining[c];
        word[position] = c;
        count += literal(word, position + 1, Math.max(used, c + 1), remaining, d);
        ++remaining[c];
      }
    }
    return count;
  }

  public void testCanonicalWords() {
    for (int letters = 1; letters <= 5; ++letters) {
      for (int d = 2; d <= 4; ++d) {
        final Sequence seq = new SeparatedMultisetWords(1, letters, d, true);
        for (int copies = 1; copies <= 2; ++copies) {
          final int[] remaining = new int[letters];
          Arrays.fill(remaining, copies);
          final Z exact = Z.valueOf(literal(new int[copies * letters], 0, 0, remaining, d));
          assertEquals(exact, SeparatedMultisetWords.count(copies, letters, d));
          assertEquals(exact, seq.next());
        }
      }
    }
  }

  public void testRollingLayers() {
    for (int letters = 4; letters <= 7; ++letters) {
      for (int d = 2; d < letters - 1; ++d) {
        final Sequence seq = new SeparatedMultisetWords(1, letters, d, true);
        for (int copies = 1; copies <= 4; ++copies) {
          assertEquals(SeparatedMultisetWords.count(copies, letters, d), seq.next());
        }
      }
    }
  }
}

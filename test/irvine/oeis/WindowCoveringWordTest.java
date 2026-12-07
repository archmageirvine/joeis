package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the window covering transfer against literal window checks.
 * @author Gregory Morse
 */
public class WindowCoveringWordTest extends TestCase {

  private static long literal(final int[] word, final int pos, final int used, final int alphabet, final int width) {
    if (pos == word.length) {
      return 1;
    }
    long count = 0;
    for (int d = 0; d < Math.min(used + 1, alphabet); ++d) {
      word[pos] = d;
      if (pos + 1 >= width) {
        int mask = 0;
        for (int j = pos + 1 - width; j <= pos; ++j) {
          mask |= 1 << word[j];
        }
        if (Integer.bitCount(mask) != alphabet) {
          continue;
        }
      }
      count += literal(word, pos + 1, Math.max(used, d + 1), alphabet, width);
    }
    return count;
  }

  public void testColumns() {
    for (int k = 1; k <= 3; ++k) {
      for (int slack = 1; slack <= 2; ++slack) {
        final int width = k + 1 + slack;
        final Sequence seq = new WindowCoveringWordSequence(slack, k);
        for (int n = 1; n <= 3; ++n) {
          assertEquals(Z.valueOf(literal(new int[width + n - 1], 0, 0, k + 1, width)), seq.next());
        }
      }
    }
  }

  public void testTableOrder() {
    final Sequence seq = new WindowCoveringWordSequence(2, 0);
    for (final long expected : new long[] {7, 25, 13, 65, 61, 24}) {
      assertEquals(Z.valueOf(expected), seq.next());
    }
  }
}

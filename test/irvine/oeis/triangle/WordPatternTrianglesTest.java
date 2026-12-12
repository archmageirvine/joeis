package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a119.A119458;
import irvine.oeis.a119.A119825;
import irvine.oeis.a129.A129708;
import irvine.oeis.a129.A129718;
import junit.framework.TestCase;

/**
 * Literal checks for overlapping words, boundary effects and avoidance.
 * @author Gregory Morse
 */
public class WordPatternTrianglesTest extends TestCase {

  private static void verify(final Sequence seq, final int[] histogram) {
    for (final int value : histogram) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }

  private static String binary(final int n, final int word) {
    return Integer.toBinaryString((1 << n) | word).substring(1);
  }

  public void testOverlaps() {
    final Sequence seq = new A119825();
    int total = 1;
    for (int n = 0; n <= 6; ++n) {
      final int[] hist = new int[Math.max(1, n - 1)];
      for (int i = 0; i < total; ++i) {
        int word = i;
        int run = 0;
        int hits = 0;
        for (int k = 0; k < n; ++k) {
          run = word % 3 == 0 ? run + 1 : 0;
          if (run >= 3) {
            ++hits;
          }
          word /= 3;
        }
        ++hist[hits];
      }
      verify(seq, hist);
      total *= 3;
    }
  }

  public void testAvoidance() {
    final Sequence seq = new A129708();
    for (int n = 0; n <= 9; ++n) {
      final int[] hist = new int[1 + (n - 1) / 2];
      for (int i = 0; i < 1 << n; ++i) {
        final String word = binary(n, i);
        if (!word.contains("00")) {
          int hits = 0;
          for (int j = 0; j + 2 < n; ++j) {
            if (word.startsWith("010", j)) {
              ++hits;
            }
          }
          ++hist[hits];
        }
      }
      verify(seq, hist);
    }
  }

  public void testInitialRun() {
    final Sequence seq = new A129718();
    for (int n = 0; n <= 9; ++n) {
      final int[] hist = new int[1 + (n + 1) / 2];
      for (int i = 0; i < 1 << n; ++i) {
        final String word = binary(n, i);
        if (!word.contains("00")) {
          int hits = 0;
          for (int j = 0; j < n; ++j) {
            if (word.charAt(j) == '1' && (j == 0 || word.charAt(j - 1) == '0')) {
              ++hits;
            }
          }
          ++hist[hits];
        }
      }
      verify(seq, hist);
    }
  }

  public void testCircularBoundary() {
    final Sequence seq = new A119458();
    for (int n = 0; n <= 8; ++n) {
      final int[] hist = new int[n + 1];
      for (int i = 0; i < 1 << n; ++i) {
        int hits = 0;
        for (int k = 0; k < n; ++k) {
          if ((i & ((1 << k) | (1 << ((k + 1) % n)))) == 0) {
            ++hits;
          }
        }
        ++hist[hits];
      }
      verify(seq, hist);
    }
  }
}

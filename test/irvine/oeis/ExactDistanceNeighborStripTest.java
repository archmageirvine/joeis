package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for the exact-distance transfer.
 * @author Gregory Morse
 */
public class ExactDistanceNeighborStripTest extends TestCase {

  private long count(final int[] word, final int pos, final int min, final int max) {
    if (pos == word.length) {
      for (int j = 0; j < word.length; ++j) {
        final int v = word[j];
        if (v > 0 && (j - v < 0 || word[j - v] != v) && (j + v >= word.length || word[j + v] != v)) {
          return 0;
        }
      }
      return 1;
    }
    long n = 0;
    for (int v = min; v <= max; ++v) {
      word[pos] = v;
      n += count(word, pos + 1, min, max);
    }
    return n;
  }

  public void testBruteForce() {
    for (int max = 1; max <= 4; ++max) {
      for (int min = 0; min <= 1; ++min) {
        final Sequence seq = new ExactDistanceNeighborStrip(min, max);
        for (int n = 1; n <= 6; ++n) {
          assertEquals(Z.valueOf(count(new int[n], 0, min, max)), seq.next());
        }
      }
    }
  }
}

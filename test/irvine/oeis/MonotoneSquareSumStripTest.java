package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for separating the row-sum chains.
 * @author Gregory Morse
 */
public class MonotoneSquareSumStripTest extends TestCase {

  private int window(final int word, final int side, final int row) {
    return Integer.bitCount(word >>> (row * side) & ((1 << (side * side)) - 1));
  }

  private Z brute(final int height, final int side) {
    int total = 0;
    for (int word = 0; word < 1 << (height * side); ++word) {
      boolean ok = true;
      for (int row = 0; row + side < height && ok; ++row) {
        ok = window(word, side, row) <= window(word, side, row + 1);
      }
      if (ok) {
        ++total;
      }
    }
    return Z.valueOf(total);
  }

  public void testBruteForce() {
    for (int side = 2; side <= 3; ++side) {
      final Sequence seq = new MonotoneSquareSumStrip(1, 1, side, 2);
      for (int h = 1; h <= side + 2; ++h) {
        assertEquals(brute(h, side), seq.next());
      }
    }
  }
}

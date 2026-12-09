package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the weighted frontier against direct enumeration.
 * @author Gregory Morse
 */
public class BoundedAdjacentDifferenceGridSequenceTest extends TestCase {

  private long brute(final int[] board, final int width, final int at, final int palette, final int diff) {
    if (at == board.length) {
      return 1;
    }
    long count = 0;
    for (int x = 1; x <= palette; ++x) {
      if ((at % width == 0 || Math.abs(x - board[at - 1]) <= diff)
        && (at < width || Math.abs(x - board[at - width]) <= diff)) {
        board[at] = x;
        count += brute(board, width, at + 1, palette, diff);
      }
    }
    return count;
  }

  public void testA125530() {
    final BoundedAdjacentDifferenceGridSequence seq = new BoundedAdjacentDifferenceGridSequence(3, 1);
    for (final long value : new long[] {1, 3, 35, 2021}) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }

  public void testFringes() {
    for (int palette = 2; palette <= 7; ++palette) {
      for (int diff = 0; diff <= palette; ++diff) {
        final BoundedAdjacentDifferenceGridSequence seq = new BoundedAdjacentDifferenceGridSequence(palette, diff);
        for (int n = 0; n <= 2; ++n) {
          assertEquals(Z.valueOf(brute(new int[n * n], n, 0, palette, diff)), seq.next());
        }
        if (palette <= 5) {
          assertEquals(Z.valueOf(brute(new int[9], 3, 0, palette, diff)), seq.next());
        }
      }
    }
  }
}

package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test the color multiplicities against direct labeled enumeration.
 * @author Gregory Morse
 */
public class FixedColorNeighborArrayTest extends TestCase {

  private int count(final int[] board, final int width, final int colors, final int pos) {
    if (pos < board.length) {
      int total = 0;
      for (int c = 0; c < colors; ++c) {
        board[pos] = c;
        total += count(board, width, colors, pos + 1);
      }
      return total;
    }
    for (int j = 0; j < board.length; ++j) {
      int degree = 0;
      for (int k = 0; k < board.length; ++k) {
        if (board[j] == board[k] && Math.abs(j / width - k / width) + Math.abs(j % width - k % width) == 1) {
          ++degree;
        }
      }
      if (degree < 1 || degree > 2) {
        return 0;
      }
    }
    return 1;
  }

  public void testColors() {
    for (int q = 2; q <= 5; ++q) {
      final FixedColorNeighborArray array = new FixedColorNeighborArray(q);
      for (int n = 1; n <= 3; ++n) {
        for (int k = 1; k <= 3; ++k) {
          assertEquals(Z.valueOf(count(new int[n * k], k, q, 1)), array.matrixElement(n, k));
        }
      }
    }
  }
}

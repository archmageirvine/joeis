package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests a published square and independent enumeration on small rectangles.
 * @author Gregory Morse
 */
public class ResiduePrefixSumArrayTest extends TestCase {

  private static final int[] DR = {0, -1, -1, -1};
  private static final int[] DC = {-1, 0, -1, 1};

  private long brute(final int[][] board, final int q, final int[] offsets, final int p) {
    final int rows = board.length;
    final int cols = board[0].length;
    if (p == rows * cols) {
      return 1;
    }
    final int r = p / cols;
    final int c = p % cols;
    long count = 0;
    for (int x = 0; x < q; ++x) {
      boolean valid = true;
      for (int d = 0; d < offsets.length; ++d) {
        int sum = offsets[d];
        for (int i = r + DR[d], j = c + DC[d]; i >= 0 && j >= 0 && j < cols; i += DR[d], j += DC[d]) {
          sum += board[i][j];
        }
        if (x == sum % q) {
          valid = false;
          break;
        }
      }
      if (valid) {
        board[r][c] = x;
        count += brute(board, q, offsets, p + 1);
      }
    }
    return count;
  }

  public void testA238805() {
    final ResiduePrefixSumArray array = new ResiduePrefixSumArray(1, 1, 1, 3, 1, 1);
    final long[] terms = {2, 8, 48, 468, 7502};
    for (int i = 0; i < terms.length; ++i) {
      assertEquals(Z.valueOf(terms[i]), array.matrixElement(i + 1, i + 1));
    }
  }

  public void testSmallRectangles() {
    for (int q = 3; q <= 5; ++q) {
      for (final int[] shifts : new int[][] {{0, 0}, {0, 1, 2}, {2, 1, 0, 1}, {0, 0, 0, 0}}) {
        final ResiduePrefixSumArray array = new ResiduePrefixSumArray(1, 1, 1, q, shifts);
        for (int h = 1; h <= 3; ++h) {
          for (int w = 1; w <= 3; ++w) {
            assertEquals(Z.valueOf(brute(new int[h][w], q, shifts, 0)), array.matrixElement(h, w));
          }
        }
      }
    }
  }

  public void testTwoRayStrips() {
    for (int q = 3; q <= 5; ++q) {
      for (int west = 0; west < q; ++west) {
        for (int north = 0; north < q; ++north) {
          final int[] offsets = {west, north};
          final ResiduePrefixSumArray tall = new ResiduePrefixSumArray(1, 1, 1, q, offsets);
          final ResiduePrefixSumArray wide = new ResiduePrefixSumArray(1, 1, 1, q, offsets);
          // Reuse a strip state at successively longer dimensions.
          for (int size = 3; size <= 4; ++size) {
            assertEquals(Z.valueOf(brute(new int[size][2], q, offsets, 0)), tall.matrixElement(size, 2));
            assertEquals(Z.valueOf(brute(new int[2][size], q, offsets, 0)), wide.matrixElement(2, size));
          }
        }
      }
    }
  }
}

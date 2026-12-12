package irvine.oeis;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import junit.framework.TestCase;

/**
 * Tests exact image counts of lexicographically sorted inputs.
 * @author Gregory Morse
 */
public class SortedLocalMinimumImageSequenceTest extends TestCase {

  private static boolean sorted(final int[] board, final int width, final int height, final boolean rowsUp, final boolean colsUp) {
    for (int r = 1; r < height; ++r) {
      for (int c = 0; c < width; ++c) {
        final int cmp = board[r * width + c] - board[(r - 1) * width + c];
        if (cmp != 0) {
          if ((cmp > 0) != rowsUp) {
            return false;
          }
          break;
        }
      }
    }
    for (int c = 1; c < width; ++c) {
      for (int r = 0; r < height; ++r) {
        final int cmp = board[r * width + c] - board[r * width + c - 1];
        if (cmp != 0) {
          if ((cmp > 0) != colsUp) {
            return false;
          }
          break;
        }
      }
    }
    return true;
  }

  private static int distinct(final int width, final int height, final int alphabet, final Directions dirs,
                              final boolean rowsUp, final boolean colsUp, final boolean mirror) {
    final int[] digits = new int[width * height];
    int boards = 1;
    for (int k = 0; k < digits.length; ++k) {
      boards *= alphabet;
    }
    final BitSet images = new BitSet(boards);
    for (int n = 0; n < boards; ++n) {
      int t = n;
      for (int k = 0; k < digits.length; ++k) {
        digits[k] = t % alphabet;
        t /= alphabet;
      }
      if (sorted(digits, width, height, rowsUp, colsUp)) {
        int image = 0;
        for (int r = 0; r < height; ++r) {
          for (int c = 0; c < width; ++c) {
            int min = digits[r * width + c];
            for (int i = Math.max(0, r - 1); i <= Math.min(height - 1, r + 1); ++i) {
              for (int j = Math.max(0, c - 1); j <= Math.min(width - 1, c + 1); ++j) {
                if (dirs.includes(i - r, mirror ? c - j : j - c)) {
                  min = Math.min(min, digits[i * width + j]);
                }
              }
            }
            image = image * alphabet + min;
          }
        }
        images.set(image);
      }
    }
    return images.cardinality();
  }

  public void testBruteForce() {
    for (final Directions dirs : Directions.values()) {
      for (int order = 0; order < 8; ++order) {
        final boolean rowsUp = (order & 1) != 0;
        final boolean colsUp = (order & 2) != 0;
        final boolean mirror = (order & 4) != 0;
        for (int width = 1; width <= 3; ++width) {
          for (int alphabet = 2; alphabet <= 3; ++alphabet) {
            final Sequence seq = new SortedLocalMinimumImageSequence(width, alphabet, dirs, rowsUp, colsUp, mirror);
            for (int height = 1; height <= 3; ++height) {
              assertEquals(Z.valueOf(distinct(width, height, alphabet, dirs, rowsUp, colsUp, mirror)), seq.next());
            }
          }
        }
      }
    }
  }
}

package irvine.oeis;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import junit.framework.TestCase;

/**
 * Tests exact counts of distinct images against direct preimage enumeration.
 * @author Gregory Morse
 */
public class LocalMinimumImageSequenceTest extends TestCase {

  private static int distinct(final int width, final int height, final int alphabet, final Directions dirs) {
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
      int image = 0;
      for (int r = 0; r < height; ++r) {
        for (int c = 0; c < width; ++c) {
          int min = digits[r * width + c];
          for (int i = Math.max(0, r - 1); i <= Math.min(height - 1, r + 1); ++i) {
            for (int j = Math.max(0, c - 1); j <= Math.min(width - 1, c + 1); ++j) {
              if (dirs.includes(i - r, j - c)) {
                min = Math.min(min, digits[i * width + j]);
              }
            }
          }
          image = image * alphabet + min;
        }
      }
      images.set(image);
    }
    return images.cardinality();
  }

  public void testBruteForce() {
    for (final Directions dirs : Directions.values()) {
      for (int widths = 1; widths <= 3; ++widths) {
        for (int colors = 2; colors <= 4; ++colors) {
          final Sequence seq = new LocalMinimumImageSequence(widths, colors, dirs);
          for (int height = 1; height <= (colors <= 3 ? 3 : 2); ++height) {
            assertEquals(dirs + " " + widths + "x" + height + " q=" + colors,
              Z.valueOf(distinct(widths, height, colors, dirs)), seq.next());
          }
        }
      }
    }
  }
}

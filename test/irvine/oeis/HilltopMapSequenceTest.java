package irvine.oeis;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import junit.framework.TestCase;

/**
 * Tests hilltop maps against original colorings and exhaustive subsets.
 * @author Gregory Morse
 */
public class HilltopMapSequenceTest extends TestCase {

  private static int fromColorings(final int width, final int height, final int radius, final Directions dirs) {
    final int alphabet = radius + 1;
    final int[] digits = new int[width * height];
    int total = 1;
    for (int j = 0; j < digits.length; ++j) {
      total *= alphabet;
    }
    final BitSet found = new BitSet(1 << digits.length);
    for (int n = 0; n < total; ++n) {
      int t = n;
      for (int j = 0; j < digits.length; ++j) {
        digits[j] = t % alphabet;
        t /= alphabet;
      }
      int hills = 0;
      for (int y = 0; y < height; ++y) {
        for (int x = 0; x < width; ++x) {
          final int site = y * width + x;
          boolean top = true;
          for (int i = Math.max(0, y - 1); top && i <= Math.min(height - 1, y + 1); ++i) {
            for (int j = Math.max(0, x - 1); top && j <= Math.min(width - 1, x + 1); ++j) {
              top = !dirs.includes(i - y, j - x) || digits[i * width + j] <= digits[site];
            }
          }
          if (top) {
            hills |= 1 << site;
          }
        }
      }
      found.set(hills);
    }
    return found.cardinality();
  }

  private static int fromSubsets(final int width, final int height, final int radius, final Directions dirs) {
    final int size = width * height;
    final int[][] dist = new int[size][size];
    for (int a = 0; a < size; ++a) {
      for (int b = 0; b < size; ++b) {
        final int y = b / width - a / width;
        final int x = b % width - a % width;
        dist[a][b] = a == b ? 0 : Math.abs(y) <= 1 && Math.abs(x) <= 1 && dirs.includes(y, x) ? 1 : size + radius + 1;
      }
    }
    for (int k = 0; k < size; ++k) {
      for (int a = 0; a < size; ++a) {
        for (int b = 0; b < size; ++b) {
          dist[a][b] = Math.min(dist[a][b], dist[a][k] + dist[k][b]);
        }
      }
    }
    final int[] ball = new int[size];
    for (int a = 0; a < size; ++a) {
      for (int b = 0; b < size; ++b) {
        if (dist[a][b] <= radius) {
          ball[a] |= 1 << b;
        }
      }
    }
    final int full = (1 << size) - 1;
    final int[] unions = new int[1 << size];
    int total = 0;
    for (int mask = 1; mask <= full; ++mask) {
      unions[mask] = unions[mask & (mask - 1)] | ball[Integer.numberOfTrailingZeros(mask)];
      if (unions[mask] == full) {
        ++total;
      }
    }
    return total;
  }

  public void testColorings() {
    for (final Directions dirs : Directions.values()) {
      for (int width = 1; width <= 3; ++width) {
        for (int radius = 0; radius <= 2; ++radius) {
          final Sequence seq = new HilltopMapSequence(width, radius, dirs);
          for (int height = 1; height <= 3; ++height) {
            assertEquals(Z.valueOf(fromColorings(width, height, radius, dirs)), seq.next());
          }
        }
      }
    }
  }

  public void testStreamingBoundary() {
    for (final Directions dirs : Directions.values()) {
      for (int radius = 1; radius <= 4; ++radius) {
        final Sequence seq = new HilltopMapSequence(2, radius, dirs);
        for (int height = 1; height <= 2 * radius + 1; ++height) {
          assertEquals(dirs + " 2x" + height + " radius " + radius,
            Z.valueOf(fromSubsets(2, height, radius, dirs)), seq.next());
        }
      }
    }
  }
}

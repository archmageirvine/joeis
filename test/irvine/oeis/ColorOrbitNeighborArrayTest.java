package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import junit.framework.TestCase;

/**
 * Tests for color orbits counted by marked neighbors.
 * @author Gregory Morse
 */
public class ColorOrbitNeighborArrayTest extends TestCase {

  private static final int[] DIRECTIONS = {15, 7, 11, 13, 14, 3, 9, 10, 12};
  private static final int EQUAL = 16;
  private static final int MAJORITY = 32;
  private static final int CUTOFF = 64;

  private static int marked(final int[] a, final int width, final int rule) {
    int total = 0;
    for (int i = 0; i < a.length; ++i) {
      int neighbors = 0;
      int related = 0;
      for (int j = 0; j < a.length; ++j) {
        final int dr = j / width - i / width;
        final int dc = j % width - i % width;
        if (i != j && Math.abs(dr) <= 1 && Math.abs(dc) <= 1) {
          final int direction = dr == 0 ? 1 : dc == 0 ? 2 : dr == dc ? 4 : 8;
          if ((rule & direction) != 0) {
            ++neighbors;
            if ((a[i] == a[j]) == ((rule & EQUAL) != 0)) {
              ++related;
            }
          }
        }
      }
      final int limit = (rule & MAJORITY) != 0 ? neighbors / 2 : (rule & CUTOFF) != 0 ? rule >>> 7 : 0;
      if (related > limit) {
        ++total;
      }
    }
    return total;
  }

  private static void brute(final int[] word, final int pos, final int used, final int palette,
                            final int width, final int rule, final int[] histogram) {
    if (pos == word.length) {
      ++histogram[marked(word, width, rule)];
    } else {
      for (int c = 0; c < Math.min(palette, used + 1); ++c) {
        word[pos] = c;
        brute(word, pos + 1, Math.max(used, c + 1), palette, width, rule, histogram);
      }
    }
  }

  public void testColorOrbits() {
    for (final Directions direction : Directions.values()) {
      for (final boolean equal : new boolean[] {false, true}) {
        final int rule = DIRECTIONS[direction.ordinal()] | (equal ? EQUAL : 0);
        for (int q = 2; q <= 4; ++q) {
          final ColorOrbitNeighborArray exact = new ColorOrbitNeighborArray(q, direction, equal, true);
          final ColorOrbitNeighborArray atMost = new ColorOrbitNeighborArray(q, direction, equal, false);
          for (int h = 1; h <= 3; ++h) {
            for (int w = 1; w <= 3; ++w) {
              final int m = h * w;
              final int[] histogram = new int[m + 1];
              brute(new int[m], 0, 0, q, w, rule, histogram);
              int sum = 0;
              for (int j = 0; j <= m / 2; ++j) {
                sum += histogram[j];
              }
              assertEquals(Z.valueOf(histogram[m / 2]), exact.matrixElement(h, w));
              assertEquals(Z.valueOf(sum), atMost.matrixElement(h, w));
              assertEquals(Z.valueOf(histogram[m / 2]), exact.countRectangle(h, w));
              assertEquals(Z.valueOf(sum), atMost.countRectangle(h, w));
            }
          }
        }
      }
    }
  }

  public void testStrictMajority() {
    for (final Directions direction : Directions.values()) {
      for (final boolean equal : new boolean[] {false, true}) {
        final int rule = DIRECTIONS[direction.ordinal()] | (equal ? EQUAL : 0) | MAJORITY;
        for (int q = 2; q <= 4; ++q) {
          final ColorOrbitNeighborArray[] tables = {
            new ColorOrbitNeighborArray(q, direction, equal, 0),
            new ColorOrbitNeighborArray(q, direction, equal, 1),
            new ColorOrbitNeighborArray(q, direction, equal, 2),
          };
          for (int h = 1; h <= 5; ++h) {
            for (int w = 1; w <= 3; ++w) {
              final int m = h * w;
              if (m > 10) {
                continue;
              }
              final int[] histogram = new int[Math.max(m + 1, tables.length)];
              brute(new int[m], 0, 0, q, w, rule, histogram);
              for (int k = 0; k < tables.length; ++k) {
                assertEquals(Z.valueOf(histogram[k]), tables[k].matrixElement(h, w));
                assertEquals(Z.valueOf(histogram[k]), tables[k].countRectangle(h, w));
              }
            }
          }
        }
      }
    }
  }

  public void testShiftedTable() {
    final ColorOrbitNeighborArray sequence = new ColorOrbitNeighborArray(1, 2, 3, Directions.KING, true, 0);
    final int[][] pairs = {{2, 2}, {2, 3}, {3, 2}, {2, 4}, {3, 3}, {4, 2}};
    for (final int[] pair : pairs) {
      final int size = pair[0] * pair[1];
      final int[] histogram = new int[size + 1];
      brute(new int[size], 0, 0, 3, pair[1], 15 | EQUAL | MAJORITY, histogram);
      assertEquals(Z.valueOf(histogram[0]), sequence.next());
    }
  }

  public void testFixedDegree() {
    for (final Directions direction : Directions.values()) {
      for (final boolean equal : new boolean[] {false, true}) {
        for (int limit = 1; limit <= 4; ++limit) {
          final int rule = DIRECTIONS[direction.ordinal()] | (equal ? EQUAL : 0) | CUTOFF | (limit << 7);
          final int[] histogram = new int[10];
          brute(new int[9], 0, 0, 3, 3, rule, histogram);
          for (int k = 0; k <= 2; ++k) {
            final ColorOrbitNeighborArray array = new ColorOrbitNeighborArray(1, 1, 3, direction, equal, k, limit);
            assertEquals(Z.valueOf(histogram[k]), array.matrixElement(3, 3));
            assertEquals(Z.valueOf(histogram[k]), array.countRectangle(3, 3));
          }
        }
      }
    }
  }

  public void testOverflowFallback() {
    final ColorOrbitNeighborArray sequence = new ColorOrbitNeighborArray(3, Directions.VERTICAL_BOTH_DIAGONALS, false, false);
    for (final int n : new int[] {1, 2, 40, 41, 81, 82, 180}) {
      final Z expected = Z.THREE.pow(n).add(3).divide(6);
      assertEquals(expected, sequence.matrixElement(1, n));
      assertEquals(expected, sequence.countRectangle(1, n));
    }
  }
}

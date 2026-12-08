package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for binary perimeter-pattern rectangles.
 * @author Gregory Morse
 */
public class PerimeterPatternGridTest extends TestCase {

  private static boolean[] allowed(final String... words) {
    final boolean[] allowed = new boolean[256];
    for (final String word : words) {
      int bits = Integer.parseInt(word, 2);
      for (int k = 0; k < 8; ++k) {
        allowed[bits] = true;
        bits = ((bits << 1) & 255) | (bits >>> 7);
      }
    }
    return allowed;
  }

  private static long literal(final int rows, final int cols, final String... words) {
    final boolean[] ok = allowed(words);
    final int[] around = {0, 1, 2, cols + 2, 2 * cols + 2, 2 * cols + 1, 2 * cols, cols};
    long count = 0;
    for (int cells = 0; cells < 1 << (rows * cols); ++cells) {
      boolean good = true;
      for (int i = 0; good && i + 2 < rows; ++i) {
        for (int j = 0; good && j + 2 < cols; ++j) {
          int frame = 0;
          for (final int delta : around) {
            frame = (frame << 1) | ((cells >>> (i * cols + j + delta)) & 1);
          }
          good = ok[frame];
        }
      }
      if (good) {
        ++count;
      }
    }
    return count;
  }

  public void testStripTransfer() {
    for (final String[] words : new String[][] {
        {"00000000", "00000001"},
        {"00000001", "00000011"},
        {"00000001", "00000101", "00001011"},
        {"00010101", "00101011", "01010101"}
    }) {
      final PerimeterPatternGrid grid = new PerimeterPatternGrid(words);
      final PerimeterPatternDiagram diagram = new PerimeterPatternDiagram(words);
      for (int rows = 2; rows <= 4; ++rows) {
        for (int cols = 2; cols <= 4; ++cols) {
          final Z expected = Z.valueOf(literal(rows, cols, words));
          assertEquals(expected, grid.count(rows, cols));
          assertEquals(expected, diagram.count(rows, cols));
          if (rows >= 3 && cols >= 3) {
            assertEquals(expected, grid.streamingCount(rows, cols));
          }
        }
      }
    }
  }

  public void testBoundarySlabs() {
    for (final String[] words : new String[][] {
        {"00000001", "00000101", "00001011"},
        {"00000001", "00000101", "00000111"},
        {"00010101", "00101011", "01010101"}
    }) {
      final PerimeterPatternGrid grid = new PerimeterPatternGrid(words);
      final PerimeterPatternSlab slab = new PerimeterPatternSlab(words);
      for (int rows = 8; rows <= 11; ++rows) {
        for (int cols = 3; cols <= 8; ++cols) {
          final Z expected = grid.count(rows, cols);
          assertEquals(expected, slab.count(rows, cols));
          assertEquals(expected, slab.count(cols, rows));
        }
      }
    }
  }

  public void testLargeCounts() {
    final String[] words = new String[256];
    for (int k = 0; k < words.length; ++k) {
      words[k] = Integer.toBinaryString(256 + k).substring(1);
    }
    final PerimeterPatternGrid grid = new PerimeterPatternGrid(words);
    final PerimeterPatternDiagram diagram = new PerimeterPatternDiagram(words);
    assertEquals(Z.ONE.shiftLeft(75), grid.count(25, 3));
    assertEquals(Z.ONE.shiftLeft(78), grid.count(26, 3));
    assertEquals(Z.ONE.shiftLeft(78), diagram.count(26, 3));
  }
}

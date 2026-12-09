package irvine.oeis;

import java.util.ArrayList;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests translated pattern counts against complete small-grid enumeration.
 * @author Gregory Morse
 */
public class TranslatedPatternArrayTest extends TestCase {

  private static final int[][] AXES = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};

  private long brute(final int[] grid, final int rows, final int columns, final int alphabet,
                     final int[][] axes, final int[][] deltas, final int index) {
    if (index == grid.length) {
      return 1;
    }
    final int row = index / columns;
    final int column = index % columns;
    long result = 0;
    for (int d = 0; d < alphabet; ++d) {
      boolean valid = true;
      for (final int[] axis : axes) {
        final int r = row - 2 * axis[0];
        final int c = column - 2 * axis[1];
        if (r >= 0 && r < rows && c >= 0 && c < columns) {
          final int first = grid[r * columns + c];
          final int middle = grid[(row - axis[0]) * columns + column - axis[1]];
          for (final int[] delta : deltas) {
            if (middle - first == delta[0] && d - first == delta[1]) {
              valid = false;
              break;
            }
          }
          if (!valid) {
            break;
          }
        }
      }
      if (valid) {
        grid[index] = d;
        result += brute(grid, rows, columns, alphabet, axes, deltas, index + 1);
      }
    }
    return result;
  }

  public void testTransposeOfAntidiagonal() {
    final int[][] deltas = {{1, 2}};
    final int[][] axes = {{1, -1}};
    final TranslatedPatternArray seq = new TranslatedPatternArray(1, 1, 1, 3, "A", deltas);
    assertEquals(Z.valueOf(brute(new int[12], 3, 4, 3, axes, deltas, 0)), seq.matrixElement(3, 4));
    assertEquals(Z.valueOf(brute(new int[12], 4, 3, 3, axes, deltas, 0)), seq.matrixElement(4, 3));
  }

  public void testTwoPatternsOnAllAxes() {
    final int[][] deltas = {{0, 1}, {-1, 0}};
    final int[][] axes = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};
    final TranslatedPatternArray seq = new TranslatedPatternArray(1, 1, 1, 3, "ADHV", deltas);
    for (int rows = 1; rows <= 3; ++rows) {
      for (int columns = 1; columns <= 3; ++columns) {
        final int cells = rows * columns;
        assertEquals(Z.valueOf(brute(new int[cells], rows, columns, 3, axes, deltas, 0)), seq.matrixElement(rows, columns));
      }
    }
  }

  public void testUncachedWidth() {
    final ArrayList<int[]> excluded = new ArrayList<>();
    for (int first = 0; first < 3; ++first) {
      for (int middle = 0; middle < 3; ++middle) {
        for (int last = 0; last < 3; ++last) {
          if (middle != first || last != first) {
            excluded.add(new int[] {middle - first, last - first});
          }
        }
      }
    }
    // Every row is constant; the six row values are independent.
    final TranslatedPatternArray seq = new TranslatedPatternArray(1, 1, 1, 3, "H", excluded.toArray(new int[0][]));
    assertEquals(Z.THREE.pow(6), seq.matrixElement(6, 6));
  }

  public void testPackedDiagonals() {
    final ArrayList<int[]> excluded = new ArrayList<>();
    for (int first = 0; first < 3; ++first) {
      for (int middle = 0; middle < 3; ++middle) {
        for (int last = 0; last < 3; ++last) {
          if (middle != last || (middle != first && middle != first + 1)) {
            excluded.add(new int[] {middle - first, last - first});
          }
        }
      }
    }
    final int[][] deltas = excluded.toArray(new int[0][]);
    final int[][] axes = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};
    final TranslatedPatternArray seq = new TranslatedPatternArray(1, 1, 1, 3, "ADHV", deltas);
    assertEquals(Z.valueOf(brute(new int[30], 5, 6, 3, axes, deltas, 0)), seq.matrixElement(5, 6));
    assertEquals(Z.valueOf(brute(new int[30], 6, 5, 3, axes, deltas, 0)), seq.matrixElement(6, 5));
  }

  private static boolean forbidden(final int[] grid, final int columns, final int index, final int axis, final String word) {
    final int r = index / columns;
    final int c = index % columns;
    final int dy = AXES[axis][0];
    final int dx = AXES[axis][1];
    final int startR = r - dy * (word.length() - 1);
    final int startC = c - dx * (word.length() - 1);
    if (startR < 0 || startC < 0 || startC >= columns) {
      return false;
    }
    for (int j = 0; j < word.length(); ++j) {
      if (grid[(startR + j * dy) * columns + startC + j * dx] != word.charAt(j) - '0') {
        return false;
      }
    }
    return true;
  }

  private static long literal(final int[] grid, final int columns, final int alphabet, final String[][] words, final int index) {
    if (index == grid.length) {
      return 1;
    }
    long count = 0;
    for (int digit = 0; digit < alphabet; ++digit) {
      grid[index] = digit;
      boolean valid = true;
      for (int axis = 0; axis < words.length && valid; ++axis) {
        for (final String word : words[axis]) {
          if (forbidden(grid, columns, index, axis, word)) {
            valid = false;
            break;
          }
        }
      }
      if (valid) {
        count += literal(grid, columns, alphabet, words, index + 1);
      }
    }
    return count;
  }

  private static void checkLiteral(final int alphabet, final int length, final String[][] words, final int rows, final int columns) {
    final Z forward = Z.valueOf(literal(new int[rows * columns], columns, alphabet, words, 0));
    final Z reverse = Z.valueOf(literal(new int[rows * columns], rows, alphabet, words, 0));
    for (final boolean quotient : new boolean[] {false, true}) {
      final TranslatedPatternArray seq = new TranslatedPatternArray(1, 1, 1, alphabet, length,
        String.join(" ", words[0]), String.join(" ", words[1]), String.join(" ", words[2]), String.join(" ", words[3]), quotient);
      assertEquals(forward, seq.matrixElement(rows, columns));
      assertEquals(reverse, seq.matrixElement(columns, rows));
    }
  }

  public void testLiteralPairs() {
    checkLiteral(3, 2, new String[][] {{"11"}, {"22"}, {"20"}, {"01"}}, 3, 4);
    checkLiteral(2, 2, new String[][] {{}, {}, {}, {"01"}}, 2, 4);
  }

  public void testLiteralTriples() {
    checkLiteral(2, 3, new String[][] {{"000", "011"}, {"100"}, {"110"}, {"001"}}, 3, 4);
    checkLiteral(3, 3, new String[][] {{"212"}, {}, {"010"}, {"021"}}, 3, 4);
  }

  public void testDistinctPackedLiteralAxes() {
    checkLiteral(2, 3, new String[][] {{"001", "010", "011", "100", "101", "110"}, {"101"}, {"010"}, {"001"}}, 9, 10);
  }

  public void testPackedLiteralPairs() {
    checkLiteral(3, 2, new String[][] {{"01", "02", "10", "12", "20", "21"}, {"01"}, {"20"}, {"01"}}, 6, 7);
  }

  public void testWideTripleMaskAndFirstRoleQuotient() {
    final ArrayList<String> nonconstant = new ArrayList<>();
    for (int a = 0; a < 3; ++a) {
      for (int b = 0; b < 3; ++b) {
        for (int c = 0; c < 3; ++c) {
          if (a != b || b != c) {
            nonconstant.add(String.valueOf(a) + b + c);
          }
        }
      }
    }
    final String[][] words = {nonconstant.toArray(new String[0]), {"012"}, {"012"}, {"012"}};
    checkLiteral(3, 3, words, 6, 7);
    final TranslatedPatternArray seq = new TranslatedPatternArray(1, 1, 1, 3, 3,
      String.join(" ", nonconstant), "012", "012", "012", true);
    // Each row is constant. The remaining rules forbid the unbordered word 012
    // in the sequence of row values, so the one-dimensional recurrence applies.
    final Z[] counts = new Z[14];
    counts[0] = Z.ONE;
    counts[1] = Z.THREE;
    counts[2] = Z.NINE;
    for (int k = 3; k < counts.length; ++k) {
      counts[k] = counts[k - 1].multiply(3).subtract(counts[k - 3]);
    }
    assertEquals(counts[13], seq.matrixElement(13, 13));
  }
}

package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Checks the strip transfers against direct rectangle enumeration.
 * @author Gregory Morse
 */
public class ClockwiseBlockArrayTest extends TestCase {

  private static int score(final int[] a, final int width, final int position, final int direction) {
    final int[] cycle = {position, position + 1, position + width + 1, position + width};
    int count = 0;
    for (int j = 0; j < cycle.length; ++j) {
      if (a[cycle[j]] < a[cycle[(j + direction) & 3]]) {
        ++count;
      }
    }
    return count;
  }

  private static boolean compare(final ClockwiseBlockArray.Rule rule, final boolean horizontal,
                                 final int cw, final int ccw, final int other, final int reverse) {
    switch (rule) {
      case HORIZONTAL_EQUAL:
        return horizontal ? cw == other : ccw != reverse;
      case HORIZONTAL_VERTICAL_EQUAL:
        return horizontal ? cw == other : ccw == reverse;
      case HORIZONTAL_VERTICAL_DIFFERENT:
        return horizontal ? cw != other : ccw != reverse;
      case CROSS_EQUAL:
        return cw == reverse;
      case CROSS_DIFFERENT:
        return cw != reverse;
      case MONOTONE_BOTH:
        return cw >= other && ccw <= reverse;
      case MONOTONE:
        return cw >= other;
      case CONSTANT:
      case CONSTANT_NONSINGULAR:
        return cw == other;
      case NEIGHBOR_DIFFERENT:
        return cw != other;
      default:
        return true;
    }
  }

  private static boolean local(final ClockwiseBlockArray.Rule rule, final int cw, final int ccw,
                               final int a, final int b, final int c, final int d) {
    switch (rule) {
      case ONE:
        return cw == 1;
      case TWO:
        return cw == 2;
      case CONSTANT_NONSINGULAR:
        return a * d != b * c;
      case ONE_NONSINGULAR:
        return cw == 1 && a * d != b * c;
      case TWO_NONSINGULAR:
        return cw == 2 && a * d != b * c;
      case BALANCED:
        return cw == ccw;
      case UNBALANCED:
        return cw != ccw;
      case AT_MOST_REVERSE:
        return cw <= ccw;
      case BALANCED_UNEQUAL:
        return cw == ccw && a != b && b != d && d != c && c != a;
      default:
        return true;
    }
  }

  private static boolean valid(final ClockwiseBlockArray.Rule rule, final int[] board,
                               final int height, final int width) {
    for (int r = 0; r + 1 < height; ++r) {
      for (int c = 0; c + 1 < width; ++c) {
        final int p = r * width + c;
        final int clockwise = score(board, width, p, 1);
        final int reverse = score(board, width, p, -1);
        if (!local(rule, clockwise, reverse, board[p], board[p + 1], board[p + width], board[p + width + 1])) {
          return false;
        }
        if (c > 0 && !compare(rule, true, clockwise, reverse, score(board, width, p - 1, 1), score(board, width, p - 1, -1))) {
          return false;
        }
        if (r > 0 && !compare(rule, false, clockwise, reverse, score(board, width, p - width, 1), score(board, width, p - width, -1))) {
          return false;
        }
      }
    }
    return true;
  }

  private static long brute(final ClockwiseBlockArray.Rule rule, final int alphabet,
                            final int height, final int width) {
    final int[] cells = new int[height * width];
    long count = 0;
    final int limit = Z.valueOf(alphabet).pow(cells.length).intValueExact();
    for (int packed = 0; packed < limit; ++packed) {
      int value = packed;
      for (int j = 0; j < cells.length; ++j, value /= alphabet) {
        cells[j] = value % alphabet;
      }
      if (valid(rule, cells, height, width)) {
        ++count;
      }
    }
    return count;
  }

  public void testAllRules() {
    for (final ClockwiseBlockArray.Rule rule : ClockwiseBlockArray.Rule.values()) {
      for (int q = 2; q <= 4; ++q) {
        final ClockwiseBlockArray a = new ClockwiseBlockArray(q, rule);
        for (int m = 2; m <= 3; ++m) {
          for (int n = 2; n <= 3; ++n) {
            if (m * n < 9 || q < 4) {
              assertEquals(rule + ":" + q + ":" + m + "x" + n, Z.valueOf(brute(rule, q, m, n)), a.matrixElement(m - 1, n - 1));
            }
          }
        }
      }
    }
  }

  public void testWideAndLargeCounts() {
    for (final ClockwiseBlockArray.Rule rule : ClockwiseBlockArray.Rule.values()) {
      final ClockwiseBlockArray array = new ClockwiseBlockArray(4, rule);
      final Z expected = array.matrixElement(50, 2);
      assertEquals(rule.toString(), expected, array.wideCount(50, 2));
    }
  }
}

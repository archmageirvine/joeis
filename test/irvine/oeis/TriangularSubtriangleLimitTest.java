package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.TriangularSubtriangleLimit.Symmetry;
import junit.framework.TestCase;

/**
 * Exhaustive tests of small binary triangular grids.
 * @author Gregory Morse
 */
public class TriangularSubtriangleLimitTest extends TestCase {

  private static int bit(final int grid, final int row, final int col) {
    return (grid >>> (row * (row + 1) / 2 + col)) & 1;
  }

  private static boolean symmetric(final int grid, final int n, final Symmetry symmetry) {
    for (int r = 0; r < n; ++r) {
      for (int c = 0; c <= r; ++c) {
        final int value = bit(grid, r, c);
        if ((symmetry == Symmetry.ROTATION || symmetry == Symmetry.BOTH)
          && value != bit(grid, n - 1 - c, r - c)) {
          return false;
        }
        if ((symmetry == Symmetry.MIRROR || symmetry == Symmetry.BOTH)
          && value != bit(grid, n - 1 - c, n - 1 - r)) {
          return false;
        }
      }
    }
    return true;
  }

  private static boolean valid(final int grid, final int n, final int side, final int limit, final boolean uprightOnly) {
    for (int r = 0; r <= n - side; ++r) {
      for (int c = 0; c <= r; ++c) {
        int sum = 0;
        for (int i = 0; i < side; ++i) {
          for (int j = 0; j <= i; ++j) {
            sum += bit(grid, r + i, c + j);
          }
        }
        if (sum > limit) {
          return false;
        }
      }
    }
    if (!uprightOnly) {
      for (int r = 1 - side; r < n; ++r) {
        for (int c = 1 - side; c < n; ++c) {
          int sum = 0;
          for (int i = 0; i < side; ++i) {
            for (int j = i; j < side; ++j) {
              if (r + i >= 0 && r + i < n && c + j >= 0 && c + j <= r + i) {
                sum += bit(grid, r + i, c + j);
              }
            }
          }
          if (sum > limit) {
            return false;
          }
        }
      }
    }
    return true;
  }

  private static long literal(final int n, final int side, final int limit, final boolean uprightOnly, final Symmetry symmetry) {
    long count = 0;
    for (int grid = 0; grid < 1 << (n * (n + 1) / 2); ++grid) {
      if (symmetric(grid, n, symmetry) && valid(grid, n, Math.min(side, n), limit, uprightOnly)) {
        ++count;
      }
    }
    return count;
  }

  public void testAllSmallGrids() {
    for (final Symmetry sym : Symmetry.values()) {
      for (final boolean uprightOnly : new boolean[] {false, true}) {
        for (int side = 2; side <= 5; ++side) {
          for (int limit = 1; limit <= 4; ++limit) {
            final Sequence seq = new TriangularSubtriangleLimit(side, limit, uprightOnly, sym);
            for (int n = 0; n <= 5; ++n) {
              assertEquals(Z.valueOf(literal(n, side, limit, uprightOnly, sym)), seq.next());
            }
          }
        }
      }
    }
  }
}

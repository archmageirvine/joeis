package irvine.oeis.a198;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A198297 Minimum number of clues needed to uniquely solve an n^2 X n^2 sudoku.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A198297 extends LambdaSequence {

  // Witness from https://sudokugarden.de/en/info/canonical-form
  private static final String PUZZLE = "000000010400000000020000000000050407008000300001090000300400200050100000000806000";

  private static int choices(final int[] grid, final int n, final int pos) {
    final int side = n * n;
    final int row = pos / side;
    final int col = pos % side;
    int mask = (1 << side) - 1;
    for (int k = 0; k < side; ++k) {
      mask &= ~grid[row * side + k];
      mask &= ~grid[k * side + col];
      mask &= ~grid[(row / n * n + k / n) * side + col / n * n + k % n];
    }
    return mask;
  }

  // Branch on a cell with the fewest options. Stop at the second solution.
  private static int solve(final int[] grid, final int n) {
    int pos = -1;
    int mask = -1;
    for (int k = 0; k < grid.length; ++k) {
      if (grid[k] == 0) {
        final int options = choices(grid, n, k);
        if (options == 0) {
          return 0;
        }
        if (Integer.bitCount(options) < Integer.bitCount(mask)) {
          mask = options;
          pos = k;
        }
      }
    }
    if (pos < 0) {
      return 1;
    }
    int res = 0;
    for (int m = mask; m != 0 && res < 2; m &= m - 1) {
      grid[pos] = m & -m;
      res += solve(grid, n);
    }
    grid[pos] = 0;
    return res;
  }

  private static boolean search(final int[] grid, final int n, final int start, final int clues) {
    if (clues == 0) {
      return solve(grid, n) == 1;
    }
    for (int k = start; k <= grid.length - clues; ++k) {
      for (int m = choices(grid, n, k); m != 0; m &= m - 1) {
        grid[k] = m & -m;
        if (search(grid, n, k + 1, clues - 1)) {
          return true;
        }
      }
      grid[k] = 0;
    }
    return false;
  }

  private static Z minimum(final long n) {
    if (n >= 0 && n <= 2) {
      final int side = (int) (n * n);
      final int[] grid = new int[side * side];
      for (int k = 0; k <= grid.length; ++k) {
        if (search(grid, (int) n, 0, k)) {
          return Z.valueOf(k);
        }
      }
    } else if (n == 3) {
      // McGuire, Tugemann and Civario proved that 16 clues cannot suffice
      // (doi:10.1080/10586458.2013.870056). Verify a matching upper bound.
      final int[] grid = new int[PUZZLE.length()];
      int clues = 0;
      for (int k = 0; k < grid.length; ++k) {
        final int d = PUZZLE.charAt(k) - '0';
        if (d != 0) {
          if ((choices(grid, 3, k) & (1 << (d - 1))) == 0) {
            throw new IllegalStateException();
          }
          grid[k] = 1 << (d - 1);
          ++clues;
        }
      }
      if (clues == 16 + 1 && solve(grid, 3) == 1) {
        return Z.valueOf(clues);
      }
    }
    throw new UnsupportedOperationException("no further terms known");
  }

  /** Construct the sequence. */
  public A198297() {
    super(0, A198297::minimum);
  }
}

package irvine.oeis.a109;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A109252 Number of fair sudoku problems with n given values on a 4 x 4 grid.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A109252 extends FiniteSequence {

  private static void generate(final List<int[]> grids, final int[] grid, final int pos) {
    if (pos == grid.length) {
      grids.add(grid.clone());
      return;
    }
    int used = 0;
    for (int k = 0; k < pos; ++k) {
      if (k / 4 == pos / 4 || k % 4 == pos % 4 || (k & 10) == (pos & 10)) {
        used |= 1 << grid[k];
      }
    }
    for (int d = 0; d < 4; ++d) {
      if ((used & (1 << d)) == 0) {
        grid[pos] = d;
        generate(grids, grid, pos + 1);
      }
    }
  }

  /** Construct the sequence. */
  public A109252() {
    super(0, FINITE, new Z[0]);
    final List<int[]> grids = new ArrayList<>();
    generate(grids, new int[16], 0);
    final int[] counts = new int[17];
    for (final int[] grid : grids) {
      // Normalize the first row by symbol permutation, but compare with all other grids.
      if (grid[0] == 0 && grid[1] == 1 && grid[2] == 2) {
        final boolean[] ambiguous = new boolean[1 << 16];
        for (final int[] other : grids) {
          if (grid != other) {
            int mask = 0;
            for (int k = 0; k < 16; ++k) {
              if (grid[k] == other[k]) {
                mask |= 1 << k;
              }
            }
            ambiguous[mask] = true;
          }
        }
        // Every subset of an ambiguous set of clues is ambiguous.
        for (int mask = ambiguous.length - 1; mask >= 0; --mask) {
          if (ambiguous[mask]) {
            for (int m = mask; m != 0; m &= m - 1) {
              ambiguous[mask ^ Integer.lowestOneBit(m)] = true;
            }
          } else {
            counts[Integer.bitCount(mask)] += 24;
          }
        }
      }
    }
    for (final int count : counts) {
      add(Z.valueOf(count));
    }
  }
}

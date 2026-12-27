package irvine.oeis.a112;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A112454 Lexicographically maximal solution of any 9 X 9 sudoku, read by rows.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A112454 extends FiniteSequence {

  private static boolean search(final int[] grid, final int pos) {
    if (pos == grid.length) {
      return true;
    }
    int used = 0;
    for (int k = 0; k < pos; ++k) {
      if (k / 9 == pos / 9 || k % 9 == pos % 9 || (k / 27 == pos / 27 && k % 9 / 3 == pos % 9 / 3)) {
        used |= 1 << grid[k];
      }
    }
    for (int d = 1; d <= 9; ++d) {
      if ((used & (1 << d)) == 0) {
        grid[pos] = d;
        if (search(grid, pos + 1)) {
          return true;
        }
      }
    }
    return false;
  }

  /**
   * Construct the sequence.
   * @param largest choose lexicographically largest solution
   */
  protected A112454(final boolean largest) {
    super(1, FINITE, new Z[0]);
    final int[] grid = new int[81];
    if (!search(grid, 0)) {
      throw new IllegalStateException();
    }
    for (final int d : grid) {
      add(Z.valueOf(largest ? 10 - d : d));
    }
  }

  /** Construct the sequence. */
  public A112454() {
    this(true);
  }
}

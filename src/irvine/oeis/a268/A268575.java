package irvine.oeis.a268;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A268575 The number of alive cells in Conway's Game of Life starting with the "Die hard" initial pattern.
 * @author Georg Fischer, Gregory Morse
 */
public class A268575 extends FiniteSequence {

  /** Construct the sequence. */
  public A268575() {
    super(0, FINITE, new Z[0]);
    // No influence can propagate more than one cell per generation.
    final int h = 136;
    boolean[][] cells = new boolean[2 * h][2 * h];
    cells[h + 3][h + 2] = true;
    cells[h - 3][h + 1] = true;
    cells[h - 2][h + 1] = true;
    cells[h - 2][h] = true;
    cells[h + 2][h] = true;
    cells[h + 3][h] = true;
    cells[h + 4][h] = true;
    int count = 7;
    add(Z.valueOf(count));
    while (count != 0) {
      final boolean[][] next = new boolean[2 * h][2 * h];
      count = 0;
      for (int x = 1; x < cells.length - 1; ++x) {
        for (int y = 1; y < cells.length - 1; ++y) {
          int neighbors = cells[x][y] ? -1 : 0;
          for (int i = x - 1; i <= x + 1; ++i) {
            for (int j = y - 1; j <= y + 1; ++j) {
              if (cells[i][j]) {
                ++neighbors;
              }
            }
          }
          if (neighbors == 3 || (neighbors == 2 && cells[x][y])) {
            next[x][y] = true;
            ++count;
          }
        }
      }
      add(Z.valueOf(count));
      cells = next;
    }
  }
}

package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A124471 Benjamin Franklin's 8 X 8 magic square read by rows.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A124471 extends FiniteSequence {

  protected enum Mode { SQUARE, COLUMN, ROW }

  private static int entry(final int side, final int row, final int col) {
    // Fold the outer quarters toward the middle. Each column covers a block
    // of consecutive values, alternately reversed, before complementing odd rows.
    final int q = side / 4;
    final int t = row < q ? 2 * q - row : row < 3 * q ? row + q + 1 : side - row;
    final int block = (col + 3 * q) % side;
    final int v = block * side + ((block & 1) == 0 ? t : side + 1 - t);
    return (row & 1) == 0 ? v : side * side + 1 - v;
  }

  /**
   * Construct the sequence.
   * @param side side of Franklin's square
   * @param mode square or inverse coordinates
   */
  protected A124471(final int side, final Mode mode) {
    super(1, FINITE, new Z[0]);
    final Z[] entries = new Z[side * side];
    for (int r = 0; r < side; ++r) {
      for (int c = 0; c < side; ++c) {
        final int v = entry(side, r, c);
        if (mode == Mode.SQUARE) {
          entries[r * side + c] = Z.valueOf(v);
        } else {
          // A124473 counts rows from the top, A126129 from the bottom.
          final int row = side == 8 ? r + 1 : side - r;
          entries[v - 1] = Z.valueOf(mode == Mode.COLUMN ? c + 1 : row);
        }
      }
    }
    for (final Z value : entries) {
      add(value);
    }
  }

  /** Construct the sequence. */
  public A124471() {
    this(8, Mode.SQUARE);
  }
}

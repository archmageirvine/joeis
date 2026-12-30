package irvine.oeis;

import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/**
 * Assign the least unused nonnegative value on the selected chessboard lines.
 * @author Gregory Morse
 */
public class GreedyLineMex {

  /** Track only a fixed initial interval of queen colors. */
  static final class LowQueenColors {
    private final int[][] mLines = {new int[16], new int[16], new int[16], new int[16]};
    private final int mMask;

    LowQueenColors(final int colors) {
      if (colors < 1 || colors > Integer.SIZE) {
        throw new IllegalArgumentException("Expected 1 to " + Integer.SIZE + " colors");
      }
      mMask = -1 >>> (Integer.SIZE - colors);
    }

    private static int index(final long line) {
      return Math.toIntExact(line < 0 ? -2 * line - 1 : 2 * line);
    }

    private int[] ensure(final int direction, final int index) {
      final int[] lines = mLines[direction];
      if (index >= lines.length) {
        mLines[direction] = Arrays.copyOf(lines, Math.max(Math.addExact(index, 1), Math.multiplyExact(lines.length, 2)));
      }
      return mLines[direction];
    }

    int fill(final long x, final long y) {
      final int r = index(y);
      final int c = index(x);
      final int u = index(x - y);
      final int d = index(x + y);
      final int[] rows = ensure(0, r);
      final int[] cols = ensure(1, c);
      final int[] rising = ensure(2, u);
      final int[] falling = ensure(3, d);
      final int available = mMask & ~(rows[r] | cols[c] | rising[u] | falling[d]);
      if (available == 0) {
        // Higher colors cannot constrain any of the tracked colors.
        return -1;
      }
      final int bit = Integer.lowestOneBit(available);
      rows[r] |= bit;
      cols[c] |= bit;
      rising[u] |= bit;
      falling[d] |= bit;
      return Integer.numberOfTrailingZeros(bit);
    }
  }

  private final Map<Long, BitSet> mRows = new HashMap<>();
  private final Map<Long, BitSet> mColumns = new HashMap<>();
  private final Map<Long, BitSet> mRising = new HashMap<>();
  private final Map<Long, BitSet> mFalling = new HashMap<>();
  private final BitSet mBlocked = new BitSet();
  private final boolean mDiagonals;

  /**
   * Choose whether diagonals are restricted as well as rows and columns.
   * @param diagonals also use the two diagonal directions
   */
  public GreedyLineMex(final boolean diagonals) {
    mDiagonals = diagonals;
  }

  private BitSet line(final Map<Long, BitSet> lines, final long key) {
    return lines.computeIfAbsent(key, k -> new BitSet());
  }

  /**
   * Exclude an additional color at the next point only.
   * @param color color already used by a neighboring point
   */
  public void exclude(final int color) {
    mBlocked.set(color);
  }

  /**
   * Fill one new point.
   * @param x horizontal coordinate
   * @param y vertical coordinate
   * @return the assigned value
   */
  public int fill(final long x, final long y) {
    final BitSet row = line(mRows, y);
    final BitSet column = line(mColumns, x);
    mBlocked.or(row);
    mBlocked.or(column);
    final int value;
    if (mDiagonals) {
      final BitSet rising = line(mRising, x - y);
      final BitSet falling = line(mFalling, x + y);
      mBlocked.or(rising);
      mBlocked.or(falling);
      value = mBlocked.nextClearBit(0);
      rising.set(value);
      falling.set(value);
    } else {
      value = mBlocked.nextClearBit(0);
    }
    mBlocked.clear();
    row.set(value);
    column.set(value);
    return value;
  }
}

package irvine.oeis.base;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Counts crossings in binary rectangular grids with orthogonal adjacency.
 * @author Gregory Morse
 */
public final class GridCrossingCounts {

  /** Crossing conditions. */
  public enum Mode {
    /** Both colors cross from top to bottom. */
    BOTH,
    /** Only ones cross from top to bottom. */
    ONLY_ONES,
    /** Neither color crosses from top to bottom. */
    NEITHER,
    /** Neither color crosses in either direction. */
    NEITHER_AXIS,
    /** Ones cross from top to bottom. */
    ONES,
    /** Ones connect the upper right and lower left corners. */
    CORNERS,
    /** Ones cross using left, right, and down moves only. */
    DOWNWARD
  }

  private static final int VERTICAL = 3;
  private static final int HORIZONTAL = 12;
  private static final int BOUNDARIES = VERTICAL | HORIZONTAL;
  private static final int COLOR = 16;
  private static final int SHIFT = 5;

  private GridCrossingCounts() {
  }

  private static final class State {
    private final int[] mCells;
    private final int mCrossed;

    private State(final int[] cells, final int crossed) {
      mCells = cells;
      mCrossed = crossed;
    }

    @Override
    public int hashCode() {
      return 31 * Arrays.hashCode(mCells) + mCrossed;
    }

    @Override
    public boolean equals(final Object obj) {
      return obj instanceof State && mCrossed == ((State) obj).mCrossed && Arrays.equals(mCells, ((State) obj).mCells);
    }
  }

  private static int match(final int cell, final int color) {
    return (cell & COLOR) == color ? cell >>> SHIFT : 0;
  }

  private static State add(final State state, final int j, final int color, final int edges, final Mode mode, final boolean vacant) {
    final int[] cells = state.mCells;
    final int fresh = cells.length + 1;
    final int above = vacant ? 0 : match(cells[j], color);
    final int left = vacant || j == 0 ? 0 : match(cells[j - 1], color);
    int touched = edges;
    if (above != 0) {
      touched |= cells[j] & BOUNDARIES;
    }
    if (left != 0) {
      touched |= cells[j - 1] & BOUNDARIES;
    }
    final int inserted = vacant ? 0 : (fresh << SHIFT) | color | touched;
    int crossed = state.mCrossed;
    if (!vacant && ((touched & VERTICAL) == VERTICAL
        || mode == Mode.NEITHER_AXIS && (touched & HORIZONTAL) == HORIZONTAL)) {
      crossed |= color == 0 ? 1 : 2;
    }
    final int[] next = new int[cells.length];
    final int[] canonical = new int[fresh + 1];
    int free = 0;
    for (int k = 0; k < cells.length; ++k) {
      final int old = cells[k] >>> SHIFT;
      final int cell = k == j || old != 0 && (old == above || old == left) ? inserted : cells[k];
      final int label = cell >>> SHIFT;
      if (label != 0) {
        if (canonical[label] == 0) {
          canonical[label] = ++free;
        }
        next[k] = (canonical[label] << SHIFT) | (cell & (BOUNDARIES | COLOR));
      }
    }
    return new State(next, crossed);
  }

  private static int boundaries(final int r, final int c, final int height, final int width,
                                final boolean transpose, final Mode mode) {
    if (mode == Mode.CORNERS) {
      return (r == 0 && c == width - 1 ? 1 : 0) | (r == height - 1 && c == 0 ? 2 : 0);
    }
    final int acrossRows = (r == 0 ? 1 : 0) | (r == height - 1 ? 2 : 0);
    final int acrossColumns = (c == 0 ? 1 : 0) | (c == width - 1 ? 2 : 0);
    final int main = transpose ? acrossColumns : acrossRows;
    return mode == Mode.NEITHER_AXIS ? main | ((transpose ? acrossRows : acrossColumns) << 2) : main;
  }

  private static boolean accepts(final int crossed, final Mode mode) {
    switch (mode) {
      case BOTH:
        return crossed == 3;
      case NEITHER:
      case NEITHER_AXIS:
        return crossed == 0;
      default:
        return crossed == 2;
    }
  }

  private static Z undirected(final int rows, final int cols, final Mode mode) {
    final int width = Math.min(rows, cols);
    final int height = Math.max(rows, cols);
    final boolean vacant = mode == Mode.ONES || mode == Mode.CORNERS;
    Map<State, Z> counts = Map.of(new State(new int[width], 0), Z.ONE);
    for (int r = 0; r < height; ++r) {
      for (int c = 0; c < width; ++c) {
        final Map<State, Z> next = new HashMap<>();
        final int edges = boundaries(r, c, height, width, rows < cols, mode);
        for (final Map.Entry<State, Z> entry : counts.entrySet()) {
          for (int color = 0; color <= COLOR; color += COLOR) {
            final State child = add(entry.getKey(), c, color, edges, mode, vacant && color == 0);
            if (mode != Mode.NEITHER_AXIS && mode != Mode.NEITHER || child.mCrossed == 0) {
              next.merge(child, entry.getValue(), Z::add);
            }
          }
        }
        counts = next;
      }
    }
    Z total = Z.ZERO;
    for (final Map.Entry<State, Z> entry : counts.entrySet()) {
      if (accepts(entry.getKey().mCrossed, mode)) {
        total = total.add(entry.getValue());
      }
    }
    return total;
  }

  private static Z downward(final int rows, final int cols) {
    final Z all = Z.ONE.shiftLeft(cols).subtract(1);
    Map<Z, Z> counts = Map.of(all, Z.ONE);
    for (int r = 0; r < rows; ++r) {
      final Map<Z, Z> next = new HashMap<>();
      for (Z open = Z.ONE; open.compareTo(all) <= 0; open = open.add(1)) {
        for (final Map.Entry<Z, Z> entry : counts.entrySet()) {
          Z reached = open.and(entry.getKey());
          if (!reached.isZero()) {
            while (true) {
              final Z more = open.and(reached.shiftLeft(1).or(reached.shiftRight(1))).or(reached);
              if (more.equals(reached)) {
                break;
              }
              reached = more;
            }
            next.merge(reached, entry.getValue(), Z::add);
          }
        }
      }
      counts = next;
    }
    Z total = Z.ZERO;
    for (final Z count : counts.values()) {
      total = total.add(count);
    }
    return total;
  }

  /**
   * Count binary arrays with the specified crossing condition.
   * @param rows number of rows
   * @param cols number of columns
   * @param mode crossing condition
   * @return the number of arrays
   */
  public static Z count(final int rows, final int cols, final Mode mode) {
    if (Math.min(rows, cols) < 1) {
      throw new IllegalArgumentException("Positive grid dimensions required");
    }
    return mode == Mode.DOWNWARD ? downward(rows, cols) : undirected(rows, cols, mode);
  }
}

package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Three-colorings of a rectangle with different colors across each block diagonal.
 * @author Gregory Morse
 */
public final class DiagonalColorArray {

  private static void extend(final Z[] next, final int[][] colors, final int[] allowed,
                             final int k, final int code, final Z count) {
    if (k == allowed.length) {
      next[code] = next[code] == null ? count : next[code].add(count);
    } else {
      for (final int digit : colors[allowed[k]]) {
        extend(next, colors, allowed, k + 1, code * 3 + digit, count);
      }
    }
  }

  private static int size(final int length) {
    int states = 1;
    for (int j = 0; j < length; ++j) {
      states = Math.multiplyExact(states, 3);
    }
    return states;
  }

  private static Z component(final int height, final int width, final int parity) {
    final int[][] colors = {{}, {0}, {1}, {0, 1}, {2}, {0, 2}, {1, 2}, {0, 1, 2}};
    int aboveStart = parity;
    Z[] state = new Z[size((width + 1 - aboveStart) / 2)];
    Arrays.fill(state, Z.ONE);
    final int[] previous = new int[(width + 1) / 2];
    for (int r = 1; r < height; ++r) {
      final int start = 1 - aboveStart;
      final int length = (width + 1 - start) / 2;
      final int aboveLength = (width + 1 - aboveStart) / 2;
      final Z[] next = new Z[size(length)];
      final int[] allowed = new int[length];
      for (int k = 0; k < state.length; ++k) {
        final Z count = state[k];
        if (count != null) {
          int code = k;
          for (int i = aboveLength - 1; i >= 0; --i) {
            previous[i] = code % 3;
            code /= 3;
          }
          for (int j = 0; j < length; ++j) {
            final int column = 2 * j + start;
            int mask = 7;
            if (column > 0) {
              mask &= ~(1 << previous[j - aboveStart]);
            }
            if (column + 1 < width) {
              mask &= ~(1 << previous[j + start]);
            }
            allowed[j] = mask;
          }
          extend(next, colors, allowed, 0, 0, count);
        }
      }
      state = next;
      aboveStart = start;
    }
    Z total = Z.ZERO;
    for (final Z value : state) {
      if (value != null) {
        total = total.add(value);
      }
    }
    return total;
  }

  /**
   * Count colorings for the given dimensions.
   */
  public Z get(final int rows, final int columns) {
    final int width = Math.min(rows, columns);
    final int height = Math.max(rows, columns);
    // Edges across block diagonals preserve checkerboard parity.
    return component(height, width, 0).multiply(component(height, width, 1));
  }
}

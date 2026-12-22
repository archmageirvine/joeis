package irvine.oeis;

import java.util.Arrays;

/**
 * Greedy row-major coloring with row, column and sliding square constraints.
 * @author Gregory Morse
 */
public final class GreedyMooreGrid {

  private GreedyMooreGrid() { }

  /**
   * Count the symbols used in the greedy filling.
   * @param side side of the board
   * @param block side of the sliding square
   * @return largest symbol assigned, with symbols starting at one
   */
  public static int colors(final int side, final int block) {
    if (block >= side) {
      return Math.multiplyExact(side, side);
    }
    // At most this many earlier neighbors can exclude a color.
    final int colorBound = Math.min(Math.multiplyExact(side, side), 2 * side - 1 + (block - 1) * (2 * block - 1));
    final int words = (colorBound + 63) / 64;
    final long[][] columnColors = new long[side][words];
    final long[] rowColors = new long[words];
    final int[][] recent = new int[block][side];
    final int[] counts = new int[colorBound];
    int maximum = 0;
    for (int i = 0; i < side; ++i) {
      Arrays.fill(rowColors, 0);
      Arrays.fill(counts, 0);
      final int[][] neighbors = new int[Math.min(i, block - 1)][];
      for (int k = 0; k < neighbors.length; ++k) {
        neighbors[k] = recent[(i - 1 - k) % block];
        for (int j = 0; j < block; ++j) {
          ++counts[neighbors[k][j]];
        }
      }
      final int[] row = recent[i % block];
      for (int j = 0; j < side; ++j) {
        final long[] column = columnColors[j];
        int word = 0;
        int color;
        while (true) {
          long candidates = ~(rowColors[word] | column[word]);
          while (candidates != 0 && counts[(word << 6) + Long.numberOfTrailingZeros(candidates)] != 0) {
            candidates &= candidates - 1;
          }
          if (candidates != 0) {
            final long bit = Long.lowestOneBit(candidates);
            rowColors[word] |= bit;
            column[word] |= bit;
            color = (word << 6) + Long.numberOfTrailingZeros(bit);
            break;
          }
          ++word;
        }
        row[j] = color;
        maximum = Math.max(maximum, color);
        final int out = j - block + 1;
        final int in = j + block;
        for (final int[] neighbor : neighbors) {
          if (out >= 0) {
            --counts[neighbor[out]];
          }
          if (in < side) {
            ++counts[neighbor[in]];
          }
        }
      }
    }
    return maximum + 1;
  }
}

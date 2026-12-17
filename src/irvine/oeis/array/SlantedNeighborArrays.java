package irvine.oeis.array;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Arrays with a prescribed neighbor color along a horizontal or antidiagonal edge.
 * @author Gregory Morse
 */
public class SlantedNeighborArrays extends UpperLeftTriangle {

  private final int mColors;
  private final boolean mSuccessor;
  private final boolean mProper;

  /**
   * Construct the array.
   * @param colors number of colors
   * @param successor require the cyclic successor and fix the first color to zero,
   * otherwise require the complementary color
   * @param proper forbid equal neighbors
   */
  public SlantedNeighborArrays(final int colors, final boolean successor, final boolean proper) {
    super(1, 1, 1, -1);
    mColors = colors;
    mSuccessor = successor;
    mProper = proper;
    hasRAM(true);
  }

  private int target(final int c) {
    return mSuccessor ? (c + 1) % mColors : mColors - 1 - c;
  }

  // Sweep in increasing order of 2*r+c, breaking ties by decreasing row.
  // The left and northeast neighbors are at the head of the queue, each
  // represented by twice its color plus one if it still needs a match.
  private Z[] step(final Z[] counts, final int r, final int c, final int rows, final int cols) {
    final int base = 2 * mColors;
    final boolean left = c > 0;
    final boolean ne = r > 0 && c + 1 < cols;
    final boolean drop = ne && c + 2 == cols;
    final boolean keep = c + 1 < cols || r + 1 < rows;
    final int place = counts.length / (left ? base : 1) / (drop ? base : 1);
    final Z[] next = new Z[keep ? Math.multiplyExact(place, base) : place];
    for (int s = 0; s < counts.length; ++s) {
      final Z count = counts[s];
      if (count != null) {
        final int a = left ? s % base / 2 : -1;
        final int tail = left ? s / base : s;
        final int b = ne ? tail % base / 2 : -1;
        final boolean forced = left && (s & 1) != 0;
        final int first = forced ? target(a) : 0;
        final int end = forced || (mSuccessor && r == 0 && c == 0) ? first + 1 : mColors;
        for (int color = first; color < end; ++color) {
          if (mProper && (color == a || color == b)) {
            continue;
          }
          final int rest = ne && target(b) == color ? tail & ~1 : tail;
          final int want = target(color);
          final int need = want == a || want == b ? 0 : 1;
          if ((!drop || (rest & 1) == 0) && (keep || need == 0)) {
            final int key = (drop ? rest / base : rest) + (keep ? place * (2 * color + need) : 0);
            next[key] = next[key] == null ? count : next[key].add(count);
          }
        }
      }
    }
    return next;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (k == 1) {
      return Z.ZERO;
    }
    Z[] counts = {Z.ONE};
    for (int t = 0; t <= 2 * (n - 1) + k - 1; ++t) {
      for (int r = Math.min(n - 1, t / 2); r >= 0 && t - 2 * r < k; --r) {
        counts = step(counts, r, t - 2 * r, n, k);
      }
    }
    return counts[0] == null ? Z.ZERO : counts[0];
  }
}

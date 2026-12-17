package irvine.oeis.array;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.RunningAverageGrid;

/**
 * Rectangles with nondecreasing running averages along rows and columns.
 * Merge equivalent prefixes after each cell rather than after a whole row.
 * @author Gregory Morse
 */
public class RunningAverageRectangles extends RunningAverageGrid {

  private final int mMax;

  /**
   * Construct the array of rectangle counts.
   * @param alphabet number of values starting with zero
   */
  public RunningAverageRectangles(final int alphabet) {
    super(1, 1, 1, alphabet, Condition.NONE);
    mMax = alphabet - 1;
  }

  private static int minimum(final long sum, final int length) {
    return length == 0 ? 0 : (int) ((sum + length - 1) / length);
  }

  private long canonical(final long sum, final int length, final int left) {
    if (left == 0) {
      return 0;
    }
    final int low = minimum(sum, length);
    // The slack before the minimum rises can decrease by at most max - low per cell.
    // Once it covers all but the last cell, only the present minimum matters.
    return Math.max(sum, (long) length * low - (long) (left - 1) * (mMax - low));
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    final int width = Math.min(i, j);
    final int height = Math.max(i, j);
    final long base = (long) height * mMax + 1;
    long place = 1;
    for (int k = 0; k <= width; ++k) {
      if (place > Long.MAX_VALUE / base) {
        return super.matrixElement(i, j);
      }
      place *= base;
    }
    place /= base;
    // Low digit: current row sum. Higher digits: column sums, next column first.
    Map<Long, Z> counts = Map.of(0L, Z.ONE);
    for (int row = 0; row < height; ++row) {
      for (int col = 0; col < width; ++col) {
        final Map<Long, Z> next = new HashMap<>();
        for (final Map.Entry<Long, Z> entry : counts.entrySet()) {
          final long key = entry.getKey();
          final long west = key % base;
          final long north = key / base % base;
          final long rest = key / base - north;
          final int low = Math.max(minimum(west, col), minimum(north, row));
          for (int v = low; v <= mMax; ++v) {
            final long across = canonical(west + v, col + 1, width - col - 1);
            final long down = canonical(north + v, row + 1, height - row - 1);
            next.merge(rest + across + place * down, entry.getValue(), Z::add);
          }
        }
        counts = next;
      }
    }
    return counts.get(0L);
  }
}

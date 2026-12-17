package irvine.oeis.array;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Four-color arrays with both cyclic neighbors horizontally and along both diagonals.
 * @author Gregory Morse
 */
public class FourColorNeighbors extends UpperLeftTriangle {

  private final boolean mProper;

  /**
   * Construct the array with upper left color zero.
   * @param proper forbid equal neighbors
   */
  protected FourColorNeighbors(final boolean proper) {
    super(1, 1, 1, -1);
    mProper = proper;
    hasRAM(true);
  }

  // Positions relative to the current cell that have already been visited.
  private int back(final int i, final int width, final boolean transpose) {
    final int col = i % width;
    int mask = !transpose && col > 0 ? 1 : 0;
    if (i >= width) {
      if (transpose) {
        mask |= 1 << (width - 1);
      }
      if (col > 0) {
        mask |= 1 << width;
      }
      if (col + 1 < width) {
        mask |= 1 << (width - 2);
      }
    }
    return mask;
  }

  // Each nibble holds a color and two bits for its unmet requirements.
  // Subtract the newest color everywhere, then
  // identify states related by negating all colors and swapping the flags.
  private long normalize(final long state, final long units, final int color) {
    final long low = state & units;
    final long rotated = state ^ (color * units) ^ ((color & 1) == 0 ? 0 : (units ^ low) << 1);
    final long reflected = (rotated ^ ((rotated & units) << 1)) & (3 * units);
    return Math.min(rotated, reflected | ((rotated & (4 * units)) << 1) | ((rotated & (8 * units)) >>> 1));
  }

  private Map<Long, Z> step(final Map<Long, Z> counts, final int i, final int size, final int width, final boolean transpose) {
    final int mask = back(i, width, transpose);
    final int future = Integer.bitCount(back(size - 1 - i, width, transpose));
    long units = future == 0 ? 0 : 1;
    long single = future == 1 ? 1 : 0;
    for (int j = 1; j <= Math.min(i, width + 1); ++j) {
      final int left = back(size - 1 - i + j, width, transpose) >>> j;
      if (left != 0) {
        units |= 1L << (4 * j);
        if (Integer.bitCount(left) == 1) {
          single |= 1L << (4 * j);
        }
      }
    }
    final Map<Long, Z> next = new HashMap<>();
    for (final Map.Entry<Long, Z> e : counts.entrySet()) {
      for (int color = 0; color < (i == 0 ? 1 : 4); ++color) {
        long s = e.getKey();
        int need = 12;
        boolean valid = true;
        for (int m = mask; m != 0; m &= m - 1) {
          final int shift = 4 * Integer.numberOfTrailingZeros(m);
          final int diff = (color - (int) (s >>> shift)) & 3;
          if (mProper && diff == 0) {
            valid = false;
            break;
          }
          if (diff == 1) {
            s &= ~(4L << shift);
            need &= ~8;
          } else if (diff == 3) {
            s &= ~(8L << shift);
            need &= ~4;
          }
        }
        final long state = (s << 4) | color | need;
        if (valid && (state & (0xCCCCCCCCCCCCCCCCL & ~(12 * units))) == 0 && (state & (state >>> 1) & (4 * single)) == 0) {
          next.merge(normalize(state & (15 * units), units, color), e.getValue(), Z::add);
        }
      }
    }
    return next;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int width = Math.min(n, k);
    if (width > 14) {
      throw new UnsupportedOperationException();
    }
    Map<Long, Z> counts = new HashMap<>();
    counts.put(0L, Z.ONE);
    for (int i = 0; i < n * k; ++i) {
      counts = step(counts, i, n * k, width, k > n);
    }
    return counts.getOrDefault(0L, Z.ZERO);
  }
}

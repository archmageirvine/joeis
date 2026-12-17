package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;
import java.util.HashMap;
import java.util.Map;

/**
 * A230805 T(n,k)=Number of nXk 0..3 arrays x(i,j) with each element horizontally or vertically next to at least one element with value (x(i,j)+1) mod 4 and at least one element with value (x(i,j)-1) mod 4, and upper left element zero.
 * @author Gregory Morse
 */
public class A230805 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A230805() {
    super(1, 1, 1, -1);
    hasRAM(true);
  }

  // The two required neighbors have opposite parity to the cell, one
  // with high bit zero and the other with high bit one. Each nibble
  // holds a color and a two-bit mask of the neighbors still required.
  private int supply(final int cell, final int color) {
    return ((cell ^ color) & 1) == 0 ? 0 : 4 << (color >> 1);
  }

  // XOR all colors with the newest color, so the newest cell is zero.
  // If the high bit changes, interchange the two requirements as well.
  private long normalize(final long state, final int color, final long units) {
    final long s = state ^ (color * units);
    return color < 2 ? s : (s & (3 * units)) | ((s & (4 * units)) << 1) | ((s & (8 * units)) >>> 1);
  }

  private Map<Long, Z> step(final Map<Long, Z> counts, final int width, final int rows, final int r, final int c) {
    final Map<Long, Z> next = new HashMap<>();
    final int shift = 4 * (width - 1);
    final long mask = -1L >>> (64 - 4 * Math.min(width, r * width + c + 1));
    final long units = mask & 0x1111111111111111L;
    final int remaining = (c + 1 < width ? 1 : 0) + (r + 1 < rows ? 1 : 0);
    for (final Map.Entry<Long, Z> e : counts.entrySet()) {
      final long state = e.getKey();
      final int north = (int) (state >>> shift);
      for (int color = 0; color < (r + c == 0 ? 1 : 4); ++color) {
        if ((north & 12 & ~supply(north, color)) != 0) {
          continue;
        }
        final long updated = c == 0 ? state : state & ~supply(0, color);
        // The western cell can only get one more neighbor, to its south.
        if (c > 0 && Integer.bitCount((int) updated & 12) > (r + 1 < rows ? 1 : 0)) {
          continue;
        }
        int need = 12;
        if (r > 0) {
          need &= ~supply(color, north & 3);
        }
        if (c > 0) {
          need &= ~supply(color, 0);
        }
        if (Integer.bitCount(need) <= remaining) {
          final long key = normalize(((updated << 4) & mask) | color | need, color, units);
          next.merge(key, e.getValue(), Z::add);
        }
      }
    }
    return next;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int width = Math.min(n, k);
    final int rows = Math.max(n, k);
    if (width > 16) {
      throw new UnsupportedOperationException();
    }
    Map<Long, Z> counts = new HashMap<>();
    counts.put(0L, Z.ONE);
    for (int r = 0; r < rows; ++r) {
      for (int c = 0; c < width; ++c) {
        counts = step(counts, width, rows, r, c);
      }
    }
    Z sum = Z.ZERO;
    for (final Z count : counts.values()) {
      sum = sum.add(count);
    }
    return sum;
  }
}

package irvine.oeis.array;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Symmetric arrays in which each cell has two like-colored orthogonal neighbors.
 * @author Gregory Morse
 */
public class SymmetricDegreeTwo extends Sequence1 {

  private final int mQ;
  private final boolean mCanonical;
  private int mN;
  private final Half[] mHalves;

  /**
   * Count arrays of even side.
   * @param q number of colors
   * @param canonical count up to relabeling instead of fixing only the first color
   */
  public SymmetricDegreeTwo(final int q, final boolean canonical) {
    mQ = q;
    mCanonical = canonical;
    mHalves = new Half[q + 1];
  }

  // Pack the color and the number of matches towards the origin in
  // each nibble of the current antidiagonal, below or on the diagonal.
  private static final class Half {
    private final int mColors;
    private Map<Long, Z> mCounts = new HashMap<>();
    private Map<Long, Z> mNext;

    private Half(final int colors) {
      mColors = colors;
      mCounts.put(0L, Z.valueOf(colors));
    }

    private void extend(final long old, final Z ways, final int row, final int col,
                        final int down, final long key, final int names, final int used) {
      final int left = (int) old & 15;
      final int above = col == 0 ? left : (int) (old >>> 4) & 15;
      final boolean diagonal = row == col;
      for (int x = 0; x < mColors; ++x) {
        final int horizontal = col > 0 && x == (left & 3) ? 1 : 0;
        if (col > 0 && (left >> 2) + down + horizontal != 2) {
          continue;
        }
        final int vertical = diagonal ? horizontal : (x == (above & 3) ? 1 : 0);
        if (row == col + 1 && (above >> 2) + 2 * vertical != 2) {
          continue;
        }
        // Relabel each new boundary by order of appearance. We count
        // all colorings in the orbit, including colors no longer visible.
        final int code = (names >>> (4 * x)) & 15;
        final int color = code == 0 ? used : code - 1;
        final long next = key | ((long) (color + 4 * (vertical + horizontal)) << (4 * col));
        if (row <= col + 1) {
          mNext.merge(next, ways, Z::add);
        } else {
          extend(col == 0 ? old : old >>> 4, ways, row - 1, col + 1, vertical, next,
            names | ((color + 1) << (4 * x)), code == 0 ? used + 1 : used);
        }
      }
    }

    private void advance(final int side) {
      mNext = new HashMap<>();
      for (final Map.Entry<Long, Z> e : mCounts.entrySet()) {
        extend(e.getKey(), e.getValue(), side - 1, 0, 0, 0L, 0, 0);
      }
      mCounts = mNext;
    }

    private Z count(final int n) {
      if (n > 1) {
        advance(2 * n - 1);
      }
      advance(2 * n);
      // Reflection in the central antidiagonal fixes its cells pointwise.
      // Match the colors and require complementary degrees on the two sides.
      Z sum = Z.ZERO;
      for (final Map.Entry<Long, Z> e : mCounts.entrySet()) {
        final long key = e.getKey();
        long other = 0;
        int colors = 0;
        for (int j = 0; j < n; ++j) {
          final int cell = (int) (key >>> (4 * j)) & 15;
          colors = Math.max(colors, (cell & 3) + 1);
          other |= (long) ((cell & 3) + 8 - (cell & 12)) << (4 * j);
        }
        final Z opposite = mCounts.get(other);
        if (opposite != null) {
          int orbit = 1;
          for (int j = 0; j < colors; ++j) {
            orbit *= mColors - j;
          }
          sum = sum.add(e.getValue().multiply(opposite.divide(orbit)));
        }
      }
      return sum;
    }
  }

  private Z count(final int q) {
    if (mHalves[q] == null) {
      mHalves[q] = new Half(q);
    }
    return mHalves[q].count(mN);
  }

  @Override
  public Z next() {
    if (++mN > Long.SIZE / 4) {
      throw new ArithmeticException("Antidiagonal exceeds a long");
    }
    final Z total = count(mQ);
    if (!mCanonical) {
      return total.divide(mQ);
    }
    // Burnside: a fixed coloring uses only fixed colors. The only
    // monochromatic solution is the two-by-two board.
    final Z mono = mN == 1 ? Z.ONE : Z.ZERO;
    return mQ == 3
      ? total.add(mono.multiply(3)).divide(6)
      : total.add(count(2).multiply(6)).add(mono.multiply(8)).divide(24);
  }
}

package irvine.oeis.array;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Symmetric arrays with restrictions on numbers of equal orthogonal neighbors.
 * @author Gregory Morse
 */
public class SymmetricNeighborCounts extends Sequence1 {

  private final int mQ;
  private final int mDegrees;
  private final boolean mCanonical;
  private int mN;
  private final Half[] mHalves;

  /**
   * Construct the counter.
   * @param q alphabet size (three or four)
   * @param degrees bit mask of allowed numbers of matches
   * @param canonical count up to relabeling instead of fixing only the first symbol
   */
  public SymmetricNeighborCounts(final int q, final int degrees, final boolean canonical) {
    if (q != 3 && q != 4) {
      throw new IllegalArgumentException();
    }
    mQ = q;
    mDegrees = degrees;
    mCanonical = canonical;
    mHalves = new Half[q + 1];
  }

  // At each boundary cell, replace counts by sums over compatible degrees.
  // Acting on one ternary digit at a time avoids comparing pairs of profiles.
  private Z[] compatible(final Z[] counts) {
    final Z[] a = counts.clone();
    for (int step = 1; step < a.length; step *= 3) {
      for (int base = 0; base < a.length; base += 3 * step) {
        for (int j = base; j < base + step; ++j) {
          final Z u = a[j];
          final Z v = a[j + step];
          final Z w = a[j + 2 * step];
          if (u != null || v != null || w != null) {
            for (int d = 0; d < 3; ++d) {
              final int mask = mDegrees >> d;
              Z t = (mask & 1) == 0 ? null : u;
              if (v != null && (mask & 2) != 0) {
                t = t == null ? v : t.add(v);
              }
              if (w != null && (mask & 4) != 0) {
                t = t == null ? w : t.add(w);
              }
              a[j + d * step] = t;
            }
          }
        }
      }
    }
    return a;
  }

  // Sweep from the top left to the central antidiagonal. Symmetry
  // leaves only the cells below or on the diagonal to be filled.
  private final class Half {
    private final int mColors;
    private Map<Integer, Z[]> mCounts = new HashMap<>();
    private Map<Integer, Z[]> mNext;
    private int mSize;
    private Z[] mWays;

    private Half(final int colors) {
      mColors = colors;
      mCounts.put(0, new Z[] {Z.valueOf(colors), null, null});
    }

    private void extend(final int old, final int col, final int need, final int degree,
                        final int place, final int key, final int names, final int used) {
      final int row = mN - 1 - col;
      for (int x = 0; x < mColors; ++x) {
        final int horizontal = col > 0 && x == (old & 3) ? 1 : 0;
        final int above = col == 0 ? old : old >>> 2;
        final int vertical = row == col ? horizontal : (x == (above & 3) ? 1 : 0);
        // A diagonal cell sees two copies of its neighbor by reflection.
        final int required = need + horizontal * (place / 3)
          + (row == col ? 0 : (row == col + 1 ? 2 : 1) * vertical * place);
        final int index = degree + (vertical + horizontal) * place;
        final int id = (names >>> (4 * x)) & 15;
        final int color = id == 0 ? used : id - 1;
        final int next = key | (color << (2 * col));
        if (row > col + 1) {
          extend(above, col + 1, required, index, 3 * place, next,
            names | ((color + 1) << (4 * x)), id == 0 ? used + 1 : used);
        } else if (mWays[required] != null) {
          final Z[] dest = mNext.computeIfAbsent(next, k -> new Z[mSize]);
          dest[index] = dest[index] == null ? mWays[required] : dest[index].add(mWays[required]);
        }
      }
    }

    private Z count() {
      if (mN > 1) {
        mSize = 1;
        for (int i = 0; i < mN; i += 2) {
          mSize *= 3;
        }
        mNext = new HashMap<>();
        for (final Map.Entry<Integer, Z[]> e : mCounts.entrySet()) {
          mWays = compatible(e.getValue());
          extend(e.getKey(), 0, 0, 0, 1, 0, 0, 0);
        }
        mCounts = mNext;
      }
      // The opposite half has the same distribution by reflection.
      // Divide by the orbit size to match the actual boundary colors.
      Z total = Z.ZERO;
      for (final Map.Entry<Integer, Z[]> e : mCounts.entrySet()) {
        int colors = 1;
        for (int k = e.getKey(); k != 0; k >>>= 2) {
          colors = Math.max(colors, (k & 3) + 1);
        }
        int orbit = 1;
        for (int j = 0; j < colors; ++j) {
          orbit *= mColors - j;
        }
        final Z[] counts = e.getValue();
        final Z[] other = compatible(counts);
        Z sum = Z.ZERO;
        for (int i = 0; i < counts.length; ++i) {
          if (counts[i] != null && other[i] != null) {
            sum = sum.add(counts[i].multiply(other[i]));
          }
        }
        total = total.add(sum.divide(orbit));
      }
      return total;
    }
  }

  private Z count(final int q) {
    if (mHalves[q] == null) {
      mHalves[q] = new Half(q);
    }
    return mHalves[q].count();
  }

  @Override
  public Z next() {
    if (++mN > Integer.SIZE) {
      throw new ArithmeticException("Color profile exceeds an int");
    }
    final Z total = count(mQ);
    if (!mCanonical) {
      return total.divide(mQ);
    }
    // Burnside: each permutation fixes precisely the boards using its fixed colors.
    return mQ == 3
      ? total.add(count(1).multiply(3)).divide(6)
      : total.add(count(2).multiply(6)).add(count(1).multiply(8)).divide(24);
  }
}

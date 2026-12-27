package irvine.math.partition;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Solid partitions by conditioning on the third plane partition.
 * Based on Hartosh Singh Bal, Recursive Word Conditioning for Higher-Dimensional
 * Partitions, arXiv:2611.34737, with three slices at the split.
 * @author Gregory Morse
 */
public final class SolidPartitions {

  private final int mN;
  private final int[] mShift;
  private final long[] mOne;
  private final Z[] mCounts;
  private final Map<String, long[]> mTails = new HashMap<>();
  private final Map<String, Floor> mFloors = new HashMap<>();
  private final Floor mEmpty;

  private SolidPartitions(final int n) {
    mN = n;
    mCounts = new Z[n + 1];
    Arrays.fill(mCounts, Z.ZERO);
    mOne = new long[n + 1];
    mOne[0] = 1;
    // A diagonal entry at (i,i) forces a square of side i+1 at that height.
    mShift = new int[(int) Math.sqrt(n)];
    int width = 0;
    for (int i = 0; i < mShift.length; ++i) {
      mShift[i] = width;
      width += Integer.SIZE - Integer.numberOfLeadingZeros(n / ((i + 1) * (i + 1)));
    }
    if (width > Integer.SIZE) {
      throw new UnsupportedOperationException();
    }
    mEmpty = new Floor(new int[mShift.length][mShift.length], null);
  }

  private long encode(final int[] a, final int[] b) {
    long v = 0;
    for (int i = 0; a[i] != 0; ++i) {
      v |= ((long) a[i] | ((long) b[i] << Integer.SIZE)) << mShift[i];
    }
    return v;
  }

  // The first two slices dominate the third. Given their main diagonals,
  // each side can be filled independently by successive interlacing pairs
  // of partitions. A floor specifies the entries forced by the third slice.
  private final class Floor {
    private final int[][] mLow;
    private final Floor mNext;
    private final Map<Long, long[]> mMemo = new HashMap<>();

    private Floor(final int[][] low, final Floor next) {
      mLow = low;
      mNext = next == null ? this : next;
    }

    private long[] side(final int[] a, final int[] b, final int room) {
      if (a[0] == 0 || room == 0) {
        return mOne;
      }
      final Long key = encode(a, b);
      long[] r = mMemo.get(key);
      if (r == null || r.length <= room) {
        r = new long[room + 1];
        successors(a, b, new int[a.length], new int[b.length], 0, 0, r);
        mMemo.put(key, r);
      }
      return r;
    }

    // Only charge for cells not already forced by the previous diagonal or floor.
    private int extra(final int i, final int x, final int old) {
      int d = 0;
      for (int j = 0; j <= i; ++j) {
        d += Math.max(0, x - Math.max(old, mLow[j][i]));
      }
      return d;
    }

    private void successors(final int[] a, final int[] b, final int[] u, final int[] v, final int i, final int cost, final long[] ways) {
      if (a[i] == 0) {
        u[i] = 0;
        v[i] = 0;
        final int left = ways.length - cost - 1;
        final long[] s = mNext.side(u, v, left);
        for (int j = 0; j <= left; ++j) {
          ways[j + cost] = Math.addExact(ways[j + cost], s[j]);
        }
        return;
      }
      for (int x = Math.max(a[i + 1], mLow[i][i]); x <= a[i]; ++x) {
        final int dx = cost + extra(i, x, a[i + 1]);
        if (dx >= ways.length) {
          break;
        }
        u[i] = x;
        for (int y = Math.max(b[i + 1], mLow[i][i]); y <= Math.min(x, b[i]); ++y) {
          final int dy = dx + extra(i, y, b[i + 1]);
          if (dy >= ways.length) {
            break;
          }
          v[i] = y;
          successors(a, b, u, v, i + 1, dy, ways);
        }
      }
    }
  }

  private Floor floor(final int[][] v, final int shift, final boolean transpose) {
    if ((transpose ? v[shift][0] : v[0][shift]) == 0) {
      return mEmpty;
    }
    final StringBuilder key = new StringBuilder();
    for (int j = 0; j < mShift.length; ++j) {
      for (int i = j; ; ++i) {
        final int h = transpose ? v[i + shift][j] : v[j][i + shift];
        key.append((char) h);
        if (h == 0) {
          break;
        }
      }
    }
    final String k = key.toString();
    Floor f = mFloors.get(k);
    if (f == null) {
      final int[][] low = new int[mShift.length][mShift.length];
      for (int j = 0; j < low.length; ++j) {
        for (int i = j; i < low.length; ++i) {
          low[j][i] = transpose ? v[i + shift][j] : v[j][i + shift];
        }
      }
      f = new Floor(low, floor(v, shift + 1, transpose));
      mFloors.put(k, f);
    }
    return f;
  }

  private final class Centre {
    private final int[][] mBase;
    private final int[] mA = new int[mShift.length + 1];
    private final int[] mB = new int[mShift.length + 1];
    private final Floor mTop;
    private final Floor mBottom;
    private final long[] mWays;

    private Centre(final int[][] v, final int room) {
      mBase = v;
      mTop = floor(v, 1, false);
      mBottom = floor(v, 1, true);
      mWays = new long[room + 1];
      enumerate(0, 0);
    }

    private int extra(final int i, final int x) {
      int d = x - mBase[i][i];
      for (int j = 0; j < i; ++j) {
        d += Math.max(0, x - mBase[j][i]) + Math.max(0, x - mBase[i][j]);
      }
      return d;
    }

    private void enumerate(final int i, final int cost) {
      final int max = i == 0 ? mWays.length - 1 + mBase[0][0] : mA[i - 1];
      final int maxB = i == 0 ? max : mB[i - 1];
      for (int x = mBase[i][i]; x <= max; ++x) {
        final int dx = cost + extra(i, x);
        if (dx >= mWays.length) {
          break;
        }
        mA[i] = x;
        if (x == 0) {
          mB[i] = 0;
          final int left = mWays.length - cost - 1;
          final long[] t = mTop.side(mA, mB, left);
          final long[] u = mBottom.side(mA, mB, left);
          for (int j = 0; j <= left; ++j) {
            for (int k = 0; k <= left - j; ++k) {
              mWays[cost + j + k] = Math.addExact(mWays[cost + j + k], Math.multiplyExact(t[j], u[k]));
            }
          }
        } else {
          for (int y = mBase[i][i]; y <= Math.min(x, maxB); ++y) {
            final int dy = dx + extra(i, y);
            if (dy >= mWays.length) {
              break;
            }
            mB[i] = y;
            enumerate(i + 1, dy);
          }
        }
      }
    }
  }

  // The remaining slices form a weakly decreasing chain inside the third.
  private long[] tail(final int[][] limit, final int room) {
    if (room == 0 || limit[0][0] == 0) {
      return mOne;
    }
    final StringBuilder key = new StringBuilder();
    for (int i = 0; limit[i][0] != 0; ++i) {
      for (int j = 0; limit[i][j] != 0; ++j) {
        key.append((char) limit[i][j]);
      }
      key.append((char) 0);
    }
    final String k = key.toString();
    long[] s = mTails.get(k);
    if (s == null || s.length <= room) {
      s = new long[room + 1];
      s[0] = 1;
      if (room == 1) {
        s[1] = 1;
      } else {
        extend(new int[limit.length][limit.length], limit, 0, 0, 0, s);
      }
      mTails.put(k, s);
    }
    return s;
  }

  private static int maximum(final int[][] v, final int i, final int j, final int bound) {
    final int m = i > 0 ? Math.min(bound, v[i - 1][j]) : bound;
    return j > 0 ? Math.min(m, v[i][j - 1]) : m;
  }

  private void extend(final int[][] v, final int[][] limit, final int i, final int j, final int cost, final long[] s) {
    final int max = maximum(v, i, j, Math.min(limit[i][j], s.length - 1 - cost));
    for (int k = 1; k <= max; ++k) {
      v[i][j] = k;
      final int base = cost + k;
      final int left = s.length - 1 - base;
      final long[] rest = tail(v, left);
      for (int z = 0; z <= left; ++z) {
        s[base + z] = Math.addExact(s[base + z], rest[z]);
      }
      if (left > 0) {
        extend(v, limit, i, j + 1, base, s);
        extend(v, limit, i + 1, 0, base, s);
      }
    }
    v[i][j] = 0;
  }

  private void accumulate(final int[][] v, final int cost) {
    int w = 0;
    while (v[0][w] > 0) {
      ++w;
    }
    int h = 0;
    while (v[h][0] > 0) {
      ++h;
    }
    // Sort the three extents by symmetry, accounting for ties.
    if (v[0][0] >= h && h >= w) {
      final int mult = h == w && w == v[0][0] ? 1 : h == w || v[0][0] == h ? 3 : 6;
      final int room = mN - 3 * cost;
      final long[] ways = new Centre(v, room).mWays;
      final long[] rest = tail(v, room);
      for (int z = 0; z <= room; ++z) {
        final Z t = Z.valueOf(ways[z]).multiply(mult);
        for (int j = 0; j <= room - z; ++j) {
          final int n = 3 * cost + z + j;
          mCounts[n] = mCounts[n].add(t.multiply(rest[j]));
        }
      }
    }
  }

  private void third(final int[][] v, final int i, final int j, final int cost, final int bound) {
    if (cost == bound) {
      accumulate(v, cost);
      return;
    }
    final int max = maximum(v, i, j, bound - cost);
    for (int k = 1; k <= max; ++k) {
      v[i][j] = k;
      third(v, i, j + 1, cost + k, bound);
      if (cost + k < bound) {
        third(v, i + 1, 0, cost + k, bound);
      }
    }
    v[i][j] = 0;
  }

  /**
   * Count solid partitions through a given size.
   * @param n maximum size
   * @return counts from 0 to n
   */
  public static Z[] count(final int n) {
    final SolidPartitions p = new SolidPartitions(n);
    final int len = n / 3 + p.mShift.length + 2;
    final int[][] v = new int[len][len];
    for (int i = 0; i <= n / 3; ++i) {
      p.third(v, 0, 0, 0, i);
    }
    return p.mCounts;
  }
}

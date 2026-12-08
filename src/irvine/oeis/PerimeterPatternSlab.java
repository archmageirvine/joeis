package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;
import irvine.util.Pair;

/**
 * Counts perimeter-pattern rectangles by joining two three-row boundary slabs.
 * @author Gregory Morse
 */
public final class PerimeterPatternSlab {

  private static final int FIRST_HEIGHT = 8;
  private static final int STATE_LIMIT = 1024;
  private static final int MEMO_LIMIT = 100000;
  private static final int CACHE_LIMIT = 1 << 18;
  private final int[] mRules;
  private final long[] mAbove;
  private final long[] mBelow;
  private final PerimeterPatternGrid mFallback;
  private final Set<Integer> mWide = new HashSet<>();
  private final Map<Integer, Transfer> mTransfers = new LinkedHashMap<>(16, 0.75f, true);
  private final Map<Integer, List<Z>> mCounts = new HashMap<>();
  private int mCached = 0;

  /**
   * Set the allowed clockwise words.
   * @param words eight-bit perimeter words
   */
  public PerimeterPatternSlab(final String... words) {
    mRules = PerimeterPatternGrid.rules(words);
    final int[] slabs = slabs(mRules);
    mAbove = projection(slabs, true);
    mBelow = projection(slabs, false);
    mFallback = new PerimeterPatternGrid(words);
  }

  private static final class Limit extends RuntimeException {
  }

  private static int[] slabs(final int[] rules) {
    final int[] masks = new int[1024];
    for (int a = 0; a < 32; ++a) {
      for (int b = 0; b < 32; ++b) {
        int choices = 0;
        for (int c = 0; c < 32; ++c) {
          boolean valid = true;
          for (int r = 0; r < 3; ++r) {
            if ((rules[(((a >>> r) & 7) << 3) | ((b >>> r) & 7)] & (1 << ((c >>> r) & 7))) == 0) {
              valid = false;
              break;
            }
          }
          if (valid) {
            choices |= 1 << c;
          }
        }
        masks[(a << 5) | b] = choices;
      }
    }
    return masks;
  }

  private static int column(final int shown, final int hidden, final boolean above) {
    return above ? (shown << 3) | hidden : shown | (hidden << 2);
  }

  private static int index(final int a, final int b, final int c) {
    return (a << 10) | (b << 8) | (c << 6);
  }

  private static long[] projection(final int[] slabs, final boolean above) {
    final long[] next = new long[4096];
    for (int a = 0; a < 4; ++a) {
      for (int b = 0; b < 4; ++b) {
        for (int c = 0; c < 4; ++c) {
          final int base = index(a, b, c);
          for (int s = 0; s < 64; ++s) {
            final int u = column(a, s >>> 3, above);
            final int v = column(b, s & 7, above);
            final int choices = slabs[(u << 5) | v];
            long allowed = 0;
            for (int bit = 0; bit < 8; ++bit) {
              if ((choices & (1 << column(c, bit, above))) != 0) {
                allowed |= 1L << (((s & 7) << 3) | bit);
              }
            }
            next[base | s] = allowed;
          }
        }
      }
    }
    return next;
  }

  private static long project(final long[] moves, final int base, final long states) {
    long next = 0;
    for (long mask = states; mask != 0; mask &= mask - 1) {
      next |= moves[base | Long.numberOfTrailingZeros(mask)];
    }
    return next;
  }

  private static Z completions(final int[] profile, final long[] moves) {
    Z[] weight = new Z[64];
    Arrays.fill(weight, Z.ONE);
    for (int at = 2; at < profile.length; ++at) {
      final Z[] next = new Z[64];
      final int base = index(profile[at - 2], profile[at - 1], profile[at]);
      for (int state = 0; state < weight.length; ++state) {
        final Z value = weight[state];
        if (value != null) {
          for (long mask = moves[base | state]; mask != 0; mask &= mask - 1) {
            final int dest = Long.numberOfTrailingZeros(mask);
            next[dest] = next[dest] == null ? value : next[dest].add(value);
          }
        }
      }
      weight = next;
    }
    Z sum = Z.ZERO;
    for (final Z value : weight) {
      if (value != null) {
        sum = sum.add(value);
      }
    }
    return sum;
  }

  private final class Profiles {
    private final Map<Pair<Integer, Pair<Long, Long>>, Boolean> mMemo = new HashMap<>();
    private final List<int[]> mProfiles = new ArrayList<>();
    private final int[] mPrefix;

    private Profiles(final int width) {
      mPrefix = new int[width];
      for (int a = 0; a < 4; ++a) {
        mPrefix[0] = a;
        for (int b = 0; b < 4; ++b) {
          mPrefix[1] = b;
          if (possible(width - 2, a, b, -1L, -1L)) {
            enumerate(2, a, b, -1L, -1L);
          }
        }
      }
    }

    private boolean possible(final int left, final int a, final int b, final long above, final long below) {
      if (left == 0) {
        return true;
      }
      final Pair<Integer, Pair<Long, Long>> key = new Pair<>((left << 4) | (a << 2) | b, new Pair<>(above, below));
      final Boolean prior = mMemo.get(key);
      if (prior != null) {
        return prior;
      }
      boolean result = false;
      for (int c = 0; c < 4; ++c) {
        final int base = index(a, b, c);
        final long u = project(mAbove, base, above);
        final long d = project(mBelow, base, below);
        if (u != 0 && d != 0 && possible(left - 1, b, c, u, d)) {
          result = true;
          break;
        }
      }
      if (mMemo.size() >= MEMO_LIMIT) {
        throw new Limit();
      }
      mMemo.put(key, result);
      return result;
    }

    private void enumerate(final int at, final int a, final int b, final long above, final long below) {
      if (at == mPrefix.length) {
        if (mProfiles.size() >= STATE_LIMIT) {
          throw new Limit();
        }
        mProfiles.add(mPrefix.clone());
        return;
      }
      for (int c = 0; c < 4; ++c) {
        final int base = index(a, b, c);
        final long u = project(mAbove, base, above);
        final long d = project(mBelow, base, below);
        if (u != 0 && d != 0 && possible(mPrefix.length - at - 1, b, c, u, d)) {
          mPrefix[at] = c;
          enumerate(at + 1, b, c, u, d);
        }
      }
    }
  }

  private boolean compatible(final int[] upper, final int[] lower) {
    int pair = 0;
    for (int at = 0; at < upper.length; ++at) {
      final int u = upper[at];
      final int d = lower[at];
      if ((u >>> 1) != (d & 1)) {
        return false;
      }
      final int col = u | ((d & 2) << 1);
      if (at >= 2 && (mRules[pair] & (1 << col)) == 0) {
        return false;
      }
      pair = ((pair & 7) << 3) | col;
    }
    return true;
  }

  private final class Transfer {
    private final Z[] mBottom;
    private final int[][] mEdges;
    private final int mWeight;
    private Z[] mWeightAbove;
    private int mHeight = FIRST_HEIGHT;

    private Transfer(final int width) {
      final List<int[]> profiles = new Profiles(width).mProfiles;
      final int size = profiles.size();
      mWeightAbove = new Z[size];
      mBottom = new Z[size];
      mEdges = new int[size][];
      int storage = 4 * size;
      for (int i = 0; i < size; ++i) {
        final int[] profile = profiles.get(i);
        mWeightAbove[i] = completions(profile, mAbove);
        mBottom[i] = completions(profile, mBelow);
        final int[] dest = new int[size];
        int used = 0;
        for (int j = 0; j < size; ++j) {
          if (compatible(profile, profiles.get(j))) {
            dest[used++] = j;
          }
        }
        mEdges[i] = Arrays.copyOf(dest, used);
        storage += used;
      }
      mWeight = storage;
    }

    private Z total() {
      Z total = Z.ZERO;
      for (int k = 0; k < mBottom.length; ++k) {
        final Z v = mWeightAbove[k];
        if (v != null) {
          total = total.add(v.multiply(mBottom[k]));
        }
      }
      return total;
    }

    private void extend(final int height, final List<Z> counts) {
      if (counts.isEmpty()) {
        counts.add(total());
      }
      while (mHeight < height) {
        final Z[] next = new Z[mEdges.length];
        for (int k = 0; k < mEdges.length; ++k) {
          final Z v = mWeightAbove[k];
          if (v != null) {
            for (final int dest : mEdges[k]) {
              next[dest] = next[dest] == null ? v : next[dest].add(v);
            }
          }
        }
        mWeightAbove = next;
        if (++mHeight - FIRST_HEIGHT == counts.size()) {
          counts.add(total());
        }
      }
    }
  }

  private void retain(final int width, final Transfer transfer) {
    if (transfer.mWeight <= CACHE_LIMIT) {
      while (mCached + transfer.mWeight > CACHE_LIMIT || mTransfers.size() >= 128) {
        final int oldest = mTransfers.keySet().iterator().next();
        mCached -= mTransfers.remove(oldest).mWeight;
      }
      mTransfers.put(width, transfer);
      mCached += transfer.mWeight;
    }
  }

  /**
   * Count rectangles with the specified dimensions.
   * @param rows number of rows
   * @param columns number of columns
   * @return the rectangle count
   */
  public Z count(final int rows, final int columns) {
    final int width = Math.min(rows, columns);
    final int height = Math.max(rows, columns);
    if (height < FIRST_HEIGHT || width < 3 || width > 512 || mWide.contains(width)) {
      return mFallback.count(rows, columns);
    }
    final List<Z> counts = mCounts.computeIfAbsent(width, k -> new ArrayList<>());
    if (counts.size() <= height - FIRST_HEIGHT) {
      Transfer transfer = mTransfers.remove(width);
      if (transfer == null) {
        try {
          transfer = new Transfer(width);
        } catch (final Limit e) {
          // A wide frontier selects the exact strip method.
          mWide.add(width);
          return mFallback.count(rows, columns);
        }
      } else {
        mCached -= transfer.mWeight;
      }
      transfer.extend(height, counts);
      retain(width, transfer);
    }
    return counts.get(height - FIRST_HEIGHT);
  }

  /**
   * Count the rectangle of dimensions n+2 by k+2.
   * @param n row index
   * @param k column index
   * @return the rectangle count
   */
  public Z rectangle(final int n, final int k) {
    return count(Math.addExact(n, 2), Math.addExact(k, 2));
  }

  /**
   * Count the square with side n+2.
   * @param n sequence index
   * @return the square count
   */
  public Z square(final long n) {
    final int side = Math.toIntExact(n + 2);
    return count(side, side);
  }
}

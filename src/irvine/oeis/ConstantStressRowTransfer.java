package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.util.array.DynamicIntArray;

/**
 * Counts constant-stress rectangles by sparse row transfer.
 * @author Gregory Morse
 */
public final class ConstantStressRowTransfer {

  private static final int CACHED_EDGES = 1 << 22;
  private static final int DENSE_LIMIT = 1 << 21;
  private final int mBase;
  private final int mStress;
  private final boolean mTilted;
  private final Map<Integer, Strip> mStrips = new LinkedHashMap<>(16, 0.75f, true);
  private final Map<Integer, List<Z>> mCounts = new HashMap<>();
  private int mCached = 0;

  /**
   * Define the block condition.
   * @param bound maximum entry
   * @param stress absolute difference between the two block diagonal sums
   * @param tilted whether adjacent entries must be distinct
   */
  public ConstantStressRowTransfer(final int bound, final int stress, final boolean tilted) {
    if (bound < 1 || bound > 7 || stress <= 0 || stress > 2 * bound) {
      throw new IllegalArgumentException();
    }
    mBase = Math.addExact(bound, 1);
    mStress = stress;
    mTilted = tilted;
  }

  private static long representative(final long value, final long reverse, final long span) {
    return Math.min(Math.min(value, reverse), span - Math.max(value, reverse));
  }

  private static int orbit(final long value, final long reverse, final long span) {
    return (value == reverse ? 1 : 2) * (value == span - value || value == span - reverse ? 1 : 2);
  }

  private final class Strip {
    private final int mWidth;
    private final int[] mOffsets;
    private final int[] mDestinations;
    private final int[] mOrbitSizes;
    private final int mMaxDegree;
    private int mHeight = 1;
    private long[] mSmall;
    private long mMaxValue = 1;
    private Z[] mLarge;

    private Strip(final int width) {
      mWidth = width;
      final Builder graph = new Builder(width);
      graph.enumerate();
      mOrbitSizes = graph.mWeights.toArray();
      mSmall = new long[mOrbitSizes.length];
      Arrays.fill(mSmall, 1);
      mOffsets = new int[mOrbitSizes.length + 1];
      int max = 0;
      for (int a = 0; a < mOrbitSizes.length; ++a) {
        final int degree = graph.mDegrees.get(a);
        mOffsets[a + 1] = Math.addExact(mOffsets[a], degree);
        max = Math.max(max, degree);
      }
      mMaxDegree = max;
      mDestinations = new int[mOffsets[mOrbitSizes.length]];
      graph.mCursor = mOffsets.clone();
      graph.mDestinations = mDestinations;
      graph.enumerate();
    }

    private int weight() {
      return mDestinations.length + mOrbitSizes.length;
    }

    private Z stepSmall() {
      final long[] next = new long[mOrbitSizes.length];
      mMaxValue = 0;
      long sum = 0;
      Z total = Z.ZERO;
      for (int a = 0; a < next.length; ++a) {
        long count = 0;
        for (int edge = mOffsets[a]; edge < mOffsets[a + 1]; ++edge) {
          count += mSmall[mDestinations[edge]];
        }
        next[a] = count;
        mMaxValue = Math.max(mMaxValue, count);
        for (int k = 0; k < mOrbitSizes[a]; ++k) {
          if (sum > Long.MAX_VALUE - count) {
            total = total.add(sum);
            sum = 0;
          }
          sum += count;
        }
      }
      mSmall = next;
      return total.add(sum);
    }

    private Z stepLarge() {
      final Z[] next = new Z[mOrbitSizes.length];
      Z total = Z.ZERO;
      for (int a = 0; a < next.length; ++a) {
        Z count = Z.ZERO;
        for (int edge = mOffsets[a]; edge < mOffsets[a + 1]; ++edge) {
          count = count.add(mLarge[mDestinations[edge]]);
        }
        next[a] = count;
        total = total.add(count.multiply(mOrbitSizes[a]));
      }
      mLarge = next;
      return total;
    }

    private void extend(final int height, final List<Z> counts) {
      while (mHeight < height) {
        if (mSmall != null && mMaxDegree != 0 && mMaxValue > Long.MAX_VALUE / mMaxDegree) {
          mLarge = new Z[mSmall.length];
          for (int a = 0; a < mSmall.length; ++a) {
            mLarge[a] = Z.valueOf(mSmall[a]);
          }
          mSmall = null;
        }
        final Z next = mSmall == null ? stepLarge() : stepSmall();
        if (++mHeight - 2 == counts.size()) {
          counts.add(next);
        }
      }
    }
  }

  private final class Builder {
    private final int mWidth;
    private final long[] mPowers;
    private final long mSpan;
    private final Z mLargeSpan;
    private final int[] mDense;
    private final int[] mTop;
    private final int[] mBottom;
    private final Map<Long, Integer> mSparse = new HashMap<>();
    private final Map<Z, Integer> mWide = new HashMap<>();
    private final DynamicIntArray mWeights = new DynamicIntArray();
    private final DynamicIntArray mDegrees = new DynamicIntArray();
    private int[] mCursor;
    private int[] mDestinations;

    private Builder(final int width) {
      mWidth = width;
      mPowers = new long[width + 1];
      mPowers[0] = 1;
      for (int k = 0; k < width; ++k) {
        final long v = mPowers[k];
        mPowers[k + 1] = v > Long.MAX_VALUE / mBase ? 0 : v * mBase;
      }
      final long length = mPowers[width];
      mSpan = length - 1;
      mDense = length > 0 && length <= DENSE_LIMIT ? new int[(int) length] : null;
      mLargeSpan = length == 0 ? Z.valueOf(mBase).pow(width).subtract(1) : null;
      mTop = length == 0 ? new int[width] : null;
      mBottom = length == 0 ? new int[width] : null;
    }

    private int register(final int weight) {
      final int index = mWeights.length();
      mWeights.set(index, weight);
      return index;
    }

    private int id(final long key, final int size) {
      if (mDense == null) {
        return mSparse.computeIfAbsent(key, k -> register(size));
      }
      final int i = (int) key;
      if (mDense[i] == 0) {
        mDense[i] = register(size) + 1;
      }
      return mDense[i] - 1;
    }

    private void edge(final int from, final int to) {
      if (mCursor == null) {
        mDegrees.increment(from);
      } else {
        mDestinations[mCursor[from]++] = to;
      }
    }

    private Z word(final int[] digits, final boolean reverse) {
      Z out = Z.ZERO;
      for (int k = 0; k < digits.length; ++k) {
        out = out.multiply(mBase).add(digits[reverse ? digits.length - 1 - k : k]);
      }
      return out;
    }

    private void wideEdge() {
      final Z top = word(mTop, false);
      final Z topBack = word(mTop, true);
      final Z topComp = mLargeSpan.subtract(top);
      final Z topBackComp = mLargeSpan.subtract(topBack);
      if (top.compareTo(topBack) <= 0 && top.compareTo(topComp) <= 0 && top.compareTo(topBackComp) <= 0) {
        final int topSize = (top.equals(topBack) ? 1 : 2) * (top.equals(topComp) || top.equals(topBackComp) ? 1 : 2);
        final int from = mWide.computeIfAbsent(top, k -> register(topSize));
        final Z bottom = word(mBottom, false);
        final Z bottomBack = word(mBottom, true);
        final Z bottomComp = mLargeSpan.subtract(bottom);
        final Z bottomBackComp = mLargeSpan.subtract(bottomBack);
        final int size = (bottom.equals(bottomBack) ? 1 : 2) * (bottom.equals(bottomComp) || bottom.equals(bottomBackComp) ? 1 : 2);
        edge(from, mWide.computeIfAbsent(bottom.min(bottomBack).min(bottomComp).min(bottomBackComp), k -> register(size)));
      }
    }

    private void append(final int at, final int a, final int b,
                        final long top, final long topBack, final long bottom, final long bottomBack) {
      if (at == mWidth) {
        if (mLargeSpan != null) {
          wideEdge();
        } else if (top == representative(top, topBack, mSpan)) {
          final int from = id(top, orbit(top, topBack, mSpan));
          final long to = representative(bottom, bottomBack, mSpan);
          edge(from, id(to, orbit(bottom, bottomBack, mSpan)));
        }
        return;
      }
      // The next vertical gap differs from the preceding gap by +/- stress.
      for (int g = b - a - mStress, sign = 0; sign < 2; ++sign, g += 2 * mStress) {
        if (mTilted && g == 0) {
          continue;
        }
        for (int x = Math.max(0, -g); x < Math.min(mBase, mBase - g); ++x) {
          final int y = x + g;
          if (!mTilted || (x != a && y != b)) {
            if (mTop != null) {
              mTop[at] = x;
              mBottom[at] = y;
            }
            append(at + 1, x, y, top * mBase + x, topBack + x * mPowers[at],
              bottom * mBase + y, bottomBack + y * mPowers[at]);
          }
        }
      }
    }

    private void enumerate() {
      // A representative cannot exceed its value complement.
      for (int a = 0; a <= (mBase - 1) / 2; ++a) {
        for (int b = 0; b < mBase; ++b) {
          if (!mTilted || a != b) {
            if (mTop != null) {
              mTop[0] = a;
              mBottom[0] = b;
            }
            append(1, a, b, a, a, b, b);
          }
        }
      }
    }
  }

  /**
   * Count rectangles with at least two rows and columns.
   * @param rows number of rows
   * @param cols number of columns
   * @return the number of rectangles
   */
  public Z count(final int rows, final int cols) {
    final int width = Math.min(rows, cols);
    final int height = Math.max(rows, cols);
    if (width < 2) {
      throw new IllegalArgumentException();
    }
    final List<Z> counts = mCounts.computeIfAbsent(width, k -> new ArrayList<>());
    if (counts.size() <= height - 2) {
      Strip strip = mStrips.get(width);
      if (strip == null) {
        strip = new Strip(width);
        final int weight = strip.weight();
        if (weight <= CACHED_EDGES) {
          while (weight + mCached > CACHED_EDGES || mStrips.size() >= 16) {
            final int oldest = mStrips.keySet().iterator().next();
            mCached -= mStrips.remove(oldest).weight();
          }
          mStrips.put(strip.mWidth, strip);
          mCached += weight;
        }
      }
      // The number of prefixes of an individual row is constant over its orbit.
      // Count all legal neighbors of the representative, retaining duplicate targets.
      strip.extend(height, counts);
    }
    return counts.get(height - 2);
  }

  /**
   * Count squares of side n+1.
   * @param n sequence index
   * @return the number of squares
   */
  public Z square(final long n) {
    final int side = Math.toIntExact(n + 1);
    return count(side, side);
  }
}

package irvine.oeis;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * King-neighbor rectangles with a sparse frontier for wide or restrictive boards.
 * @author Gregory Morse
 */
public class SparseKingNeighborTable extends KingNeighborTable {

  private final Directions mDirections;
  private final boolean mEqual;
  private final int mAllowed;
  private final Map<Directions, Map<Long, Z>> mRectangles = new EnumMap<>(Directions.class);
  private HeightFrontier mHeightFrontier;

  /**
   * Construct the array with dimensions starting at 1.
   * @param directions neighbor directions
   * @param equal count equal neighbors if true, unequal neighbors otherwise
   * @param counts allowed neighbor counts
   */
  public SparseKingNeighborTable(final Directions directions, final boolean equal, final int... counts) {
    super(directions, equal, counts);
    mDirections = directions;
    mEqual = equal;
    int mask = 0;
    for (final int count : counts) {
      mask |= 1 << count;
    }
    mAllowed = mask;
  }

  private static final class Constraint {
    private final BigInteger mKnown;
    private final long mKnownPacked;
    private final int mCenter;
    private final int mPossible;

    private Constraint(final BigInteger known, final int center, final int possible) {
      mKnown = known;
      mKnownPacked = known.longValue();
      mCenter = center;
      mPossible = possible;
    }

    private boolean accepts(final long bits, final boolean equal) {
      final boolean one = ((bits & 1L << mCenter) != 0) == equal;
      return (mPossible & 1 << Long.bitCount((one ? bits : ~bits) & mKnownPacked)) != 0;
    }

    private boolean accepts(final BigInteger bits, final boolean equal) {
      final boolean one = bits.testBit(mCenter) == equal;
      return (mPossible & 1 << (one ? bits : bits.not()).and(mKnown).bitCount()) != 0;
    }
  }

  // Store a packed frontier without boxing either its bit mask or its count.
  private static final class Layer {
    private long[] mKeys = new long[64];
    private long[] mCounts = new long[64];
    private Z[] mLarge;
    private int mSize;

    private void clear() {
      Arrays.fill(mKeys, 0);
      if (mLarge != null) {
        Arrays.fill(mLarge, null);
      }
      mSize = 0;
    }

    private int index(final long key) {
      final long hash = key * 0x9E3779B97F4A7C15L;
      final int mask = mKeys.length - 1;
      int i = (int) (hash ^ hash >>> 32) & mask;
      while (mKeys[i] != 0 && mKeys[i] != key) {
        i = (i + 1) & mask;
      }
      return i;
    }

    private Z large(final int i) {
      return mLarge == null ? null : mLarge[i];
    }

    private void grow() {
      final long[] keys = mKeys;
      final long[] counts = mCounts;
      final Z[] large = mLarge;
      mKeys = new long[Math.multiplyExact(2, keys.length)];
      mCounts = new long[mKeys.length];
      mLarge = large == null ? null : new Z[mKeys.length];
      for (int i = 0; i < keys.length; ++i) {
        if (keys[i] != 0) {
          final int j = index(keys[i]);
          mKeys[j] = keys[i];
          mCounts[j] = counts[i];
          if (mLarge != null) {
            mLarge[j] = large[i];
          }
        }
      }
    }

    private void add(final long key, final long count, final Z large) {
      int i = index(key);
      if (mKeys[i] == 0) {
        if (mSize == mKeys.length - mKeys.length / 4) {
          grow();
          i = index(key);
        }
        ++mSize;
        mKeys[i] = key;
        mCounts[i] = 0;
      }
      final Z previous = large(i);
      final long sum = mCounts[i] + count;
      if (previous == null && large == null && sum >= 0) {
        mCounts[i] = sum;
      } else {
        if (mLarge == null) {
          mLarge = new Z[mKeys.length];
        }
        mLarge[i] = (previous == null ? Z.valueOf(mCounts[i]) : previous).add(large == null ? Z.valueOf(count) : large);
      }
    }
  }

  // Direct lookup is faster in dense regimes; the bit set avoids scanning
  // the unused part of the array, and only the exceptional counts are boxed.
  private static final class DenseLayer {
    private final long[] mCounts;
    private final BitSet mActive;
    private final Map<Integer, Z> mLarge = new HashMap<>();

    private DenseLayer(final int size) {
      mCounts = new long[size];
      mActive = new BitSet(size);
    }

    private void clear() {
      mActive.clear();
      mLarge.clear();
    }

    private void add(final int key, final long count, final Z large) {
      if (!mActive.get(key)) {
        mCounts[key] = count;
        mActive.set(key);
        if (large != null) {
          mLarge.put(key, large);
        }
        return;
      }
      final Z previous = mLarge.isEmpty() ? null : mLarge.get(key);
      final long sum = mCounts[key] + count;
      if (previous == null && large == null && sum >= 0) {
        mCounts[key] = sum;
      } else {
        mLarge.put(key, (previous == null ? Z.valueOf(mCounts[key]) : previous).add(large == null ? Z.valueOf(count) : large));
      }
    }
  }

  private final class Sparse {
    private final int mRows;
    private final int mWidth;
    private final Directions mDirs;
    private final int mArea;
    private final int mFrontier;

    private Sparse(final int rows, final int width, final Directions directions) {
      mRows = rows;
      mWidth = width;
      mDirs = directions;
      mArea = rows < 0 ? 0 : Math.multiplyExact(rows, width);
      mFrontier = Math.addExact(Math.multiplyExact(2, width), 2);
    }

    private boolean inside(final int r, final int c) {
      return inside(r, c, mRows);
    }

    private boolean inside(final int r, final int c, final int rows) {
      return r >= 0 && (rows < 0 || r < rows) && c >= 0 && c < mWidth;
    }

    private Constraint check(final int pos, final int row, final int col, final int rows) {
      BigInteger known = BigInteger.ZERO;
      int unknown = 0;
      for (int dr = -1; dr <= 1; ++dr) {
        for (int dc = -1; dc <= 1; ++dc) {
          final int r = row + dr;
          final int c = col + dc;
          if (inside(r, c, rows) && mDirs.includes(dr, dc)) {
            final int index = r * mWidth + c;
            if (index <= pos) {
              known = known.setBit(pos - index);
            } else {
              ++unknown;
            }
          }
        }
      }
      final int interval = (1 << (unknown + 1)) - 1;
      int possible = 0;
      for (int k = 0; k <= known.bitCount(); ++k) {
        if ((mAllowed & interval << k) != 0) {
          possible |= 1 << k;
        }
      }
      return new Constraint(known, pos - row * mWidth - col, possible);
    }

    private Constraint[] checks(final int pos) {
      final int row = pos / mWidth;
      final int col = pos % mWidth;
      final ArrayList<Constraint> affected = new ArrayList<>();
      for (int dr = -1; dr <= 0; ++dr) {
        for (int dc = -1; dc <= 1; ++dc) {
          final int r = row + dr;
          final int c = col + dc;
          if (inside(r, c) && r * mWidth + c <= pos && (dr == 0 && dc == 0 || mDirs.includes(dr, dc))) {
            affected.add(check(pos, r, c, mRows));
          }
        }
      }
      return affected.toArray(new Constraint[0]);
    }

    private Z packed() {
      Map<Long, Z> layer = Map.of(0L, Z.ONE);
      for (int pos = 0; pos < mArea; ++pos) {
        final long mask = (1L << Math.min(pos + 1, mFrontier)) - 1;
        final Constraint[] checks = checks(pos);
        final Map<Long, Z> next = new HashMap<>();
        for (final Map.Entry<Long, Z> e : layer.entrySet()) {
          for (int b = 0; b < (pos == 0 ? 1 : 2); ++b) {
            final long bits = e.getKey() << 1 | b;
            boolean valid = true;
            for (final Constraint check : checks) {
              if (!check.accepts(bits, mEqual)) {
                valid = false;
                break;
              }
            }
            if (valid) {
              final long retained = bits & mask;
              next.merge(Math.min(retained, retained ^ mask), e.getValue(), Z::add);
            }
          }
        }
        if (next.isEmpty()) {
          return Z.ZERO;
        }
        layer = next;
      }
      Z total = Z.ZERO;
      for (final Z value : layer.values()) {
        total = total.add(value);
      }
      return total;
    }

    private Z arbitrary() {
      Map<BigInteger, Z> layer = Map.of(BigInteger.ZERO, Z.ONE);
      for (int pos = 0; pos < mArea; ++pos) {
        final BigInteger mask = BigInteger.ONE.shiftLeft(Math.min(pos + 1, mFrontier)).subtract(BigInteger.ONE);
        final Constraint[] checks = checks(pos);
        final Map<BigInteger, Z> next = new HashMap<>();
        for (final Map.Entry<BigInteger, Z> e : layer.entrySet()) {
          final BigInteger shifted = e.getKey().shiftLeft(1);
          for (int b = 0; b < (pos == 0 ? 1 : 2); ++b) {
            final BigInteger bits = b == 0 ? shifted : shifted.setBit(0);
            boolean valid = true;
            for (final Constraint check : checks) {
              if (!check.accepts(bits, mEqual)) {
                valid = false;
                break;
              }
            }
            if (valid) {
              final BigInteger retained = bits.and(mask);
              next.merge(retained.min(retained.xor(mask)), e.getValue(), Z::add);
            }
          }
        }
        if (next.isEmpty()) {
          return Z.ZERO;
        }
        layer = next;
      }
      Z total = Z.ZERO;
      for (final Z value : layer.values()) {
        total = total.add(value);
      }
      return total;
    }
  }

  private final class HeightFrontier {
    private final Sparse mGeometry;
    private final boolean mDense;
    private Layer mLayer;
    private Layer mNext;
    private DenseLayer mIndexed;
    private DenseLayer mIndexedNext;
    private int mHeight;

    private HeightFrontier(final int width, final Directions directions, final boolean dense) {
      // Until evaluating the bottom edge, further rows are unknown rather
      // than disallowed. This lets the same frontier continue to grow.
      mGeometry = new Sparse(-1, width, directions);
      mDense = dense;
      if (dense) {
        final int size = 1 << (mGeometry.mFrontier - 1);
        mIndexed = new DenseLayer(size);
        mIndexedNext = new DenseLayer(size);
        mIndexed.add(0, 1, null);
      } else {
        mLayer = new Layer();
        mNext = new Layer();
        mLayer.add(1, 1, null);
      }
    }

    private void advance(final int pos) {
      final long mask = (1L << Math.min(pos + 1, mGeometry.mFrontier)) - 1;
      final Constraint[] checks = mGeometry.checks(pos);
      mNext.clear();
      for (int i = 0; i < mLayer.mKeys.length; ++i) {
        final long key = mLayer.mKeys[i];
        if (key == 0) {
          continue;
        }
        final long top = (key - 1) << 1;
        final Z large = mLayer.large(i);
        for (int b = 0; b < (pos == 0 ? 1 : 2); ++b) {
          final long bits = top | b;
          boolean valid = true;
          for (final Constraint check : checks) {
            if (!check.accepts(bits, mEqual)) {
              valid = false;
              break;
            }
          }
          if (valid) {
            final long retained = bits & mask;
            mNext.add(Math.min(retained, retained ^ mask) + 1, mLayer.mCounts[i], large);
          }
        }
      }
      final Layer old = mLayer;
      mLayer = mNext;
      mNext = old;
    }

    private void advanceDense(final int pos) {
      final int width = mGeometry.mWidth;
      final int col = pos % width;
      final int row = pos / width;
      final Constraint left = row > 0 && col > 0 ? mGeometry.check(pos, row - 1, col - 1, -1) : null;
      final Constraint right = row > 0 && col == width - 1 ? mGeometry.check(pos, row - 1, col, -1) : null;
      final int mask = (1 << Math.min(pos + 1, mGeometry.mFrontier)) - 1;
      mIndexedNext.clear();
      for (int i = mIndexed.mActive.nextSetBit(0); i >= 0; i = mIndexed.mActive.nextSetBit(i + 1)) {
        final int top = i << 1;
        final Z large = mIndexed.mLarge.isEmpty() ? null : mIndexed.mLarge.get(i);
        for (int b = 0; b < (pos == 0 ? 1 : 2); ++b) {
          final int bits = top | b;
          if ((left == null || left.accepts(bits, mEqual)) && (right == null || right.accepts(bits, mEqual))) {
            final int retained = bits & mask;
            mIndexedNext.add(Math.min(retained, retained ^ mask), mIndexed.mCounts[i], large);
          }
        }
      }
      final DenseLayer old = mIndexed;
      mIndexed = mIndexedNext;
      mIndexedNext = old;
    }

    private boolean acceptsBottom(final long bits, final Constraint[] bottom) {
      for (final Constraint check : bottom) {
        if (!check.accepts(bits, mEqual)) {
          return false;
        }
      }
      return true;
    }

    private Z count(final int rows) {
      final int width = mGeometry.mWidth;
      final int area = Math.multiplyExact(rows, width);
      for (int pos = mHeight * width; pos < area; ++pos) {
        if (mDense) {
          if (mIndexed.mActive.isEmpty()) {
            break;
          }
          advanceDense(pos);
        } else {
          if (mLayer.mSize == 0) {
            break;
          }
          advance(pos);
        }
      }
      mHeight = rows;
      final Constraint[] bottom = new Constraint[width];
      for (int c = 0; c < width; ++c) {
        bottom[c] = mGeometry.check(area - 1, rows - 1, c, rows);
      }
      Z total = Z.ZERO;
      if (mDense) {
        for (int i = mIndexed.mActive.nextSetBit(0); i >= 0; i = mIndexed.mActive.nextSetBit(i + 1)) {
          if (acceptsBottom(i, bottom)) {
            final Z large = mIndexed.mLarge.isEmpty() ? null : mIndexed.mLarge.get(i);
            total = large == null ? total.add(mIndexed.mCounts[i]) : total.add(large);
          }
        }
        return total;
      }
      for (int i = 0; i < mLayer.mKeys.length; ++i) {
        if (mLayer.mKeys[i] != 0 && acceptsBottom(mLayer.mKeys[i] - 1, bottom)) {
          final Z large = mLayer.large(i);
          total = large == null ? total.add(mLayer.mCounts[i]) : total.add(large);
        }
      }
      return total;
    }
  }

  Z countPacked(final int rows, final int width, final Directions directions) {
    return countHeight(rows, width, directions, false);
  }

  Z countDense(final int rows, final int width, final Directions directions) {
    return new HeightFrontier(width, directions, true).count(rows);
  }

  private Z countHeight(final int rows, final int width, final Directions directions, final boolean dense) {
    final Map<Long, Z> cache = mRectangles.computeIfAbsent(directions, d -> new HashMap<>());
    final long key = (long) width << 32 | rows;
    final Z cached = cache.get(key);
    if (cached != null) {
      return cached;
    }
    if (mHeightFrontier == null || mHeightFrontier.mGeometry.mWidth != width
        || mHeightFrontier.mGeometry.mDirs != directions || mHeightFrontier.mHeight > rows
        || mHeightFrontier.mDense != dense) {
      mHeightFrontier = null;
      mHeightFrontier = new HeightFrontier(width, directions, dense);
    }
    final Z count = mHeightFrontier.count(rows);
    cache.put(key, count);
    return count;
  }

  Z countSparse(final int rows, final int width, final Directions directions) {
    final Sparse sparse = new Sparse(rows, width, directions);
    return sparse.mFrontier < Long.SIZE - 1 ? sparse.packed() : sparse.arbitrary();
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int width = Math.min(n, k);
    if (width <= 7) {
      return super.matrixElement(n, k);
    }
    final Directions direction = n < k ? mDirections.transpose() : mDirections;
    if (width <= 10 && Integer.bitCount(mAllowed) >= 5) {
      // The original dense transfer is faster at these small dense widths.
      final Map<Long, Z> cache = mRectangles.computeIfAbsent(direction, d -> new HashMap<>());
      final long key = (long) width << 32 | Math.max(n, k);
      return cache.computeIfAbsent(key, v -> {
        if (mHeightFrontier != null && mHeightFrontier.mGeometry.mWidth >= 12) {
          mHeightFrontier = null;
        }
        return super.matrixElement(n, k);
      });
    }
    return width < 30 ? countHeight(Math.max(n, k), width, direction, width <= 12 && Integer.bitCount(mAllowed) >= 4)
      : countSparse(Math.max(n, k), width, direction);
  }
}

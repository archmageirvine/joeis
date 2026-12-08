package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;
import irvine.util.array.DynamicLongArray;

/**
 * Counts arrays in which every cell x has exactly x orthogonal neighbors of color target[x].
 * @author Gregory Morse
 */
public class NeighborColorCountArray extends UpperLeftTriangle {

  private final int[] mTarget;
  private final int mBits;
  private final int mDigitMask;
  private final int mAllowed;
  private final int[][][] mTransitions;
  private final Map<Integer, MemorySequence> mStrips = new HashMap<>();

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param target color counted at each cell value, starting with zero
   */
  public NeighborColorCountArray(final int offset, final int row, final int col, final int... target) {
    super(offset, row, col, -1);
    mTarget = Arrays.copyOf(target, Math.min(target.length, 5));
    mBits = Integer.SIZE - Integer.numberOfLeadingZeros(mTarget.length - 1);
    mDigitMask = (1 << mBits) - 1;
    mAllowed = palette();
    mTransitions = transitions();
    hasRAM(true);
  }

  private boolean contains(final int mask, final int x) {
    return x >= 0 && x < mTarget.length && (mask & 1 << x) != 0;
  }

  private int palette() {
    int alive = (1 << mTarget.length) - 1;
    int reduced;
    do {
      int high = alive & ~7;
      int closed;
      do {
        closed = high;
        for (int x = 3; x < mTarget.length; ++x) {
          if (!contains(closed, mTarget[x])) {
            high &= ~(1 << x);
          }
        }
      } while (high != closed);
      // The topmost leftmost cell of such a set has at most two neighbors in it.
      reduced = alive & ~high;
      for (int x = 1; x < mTarget.length; ++x) {
        final int y = mTarget[x];
        if (!contains(alive, y) || y == 0 && mTarget[0] == x
          || y == 4 && mTarget[y] != x || x == 4 && y >= 2 && mTarget[y] == 4) {
          // In the last case, the cell above a topmost 4 has only one possible 4-neighbor.
          reduced &= ~(1 << x);
        }
      }
      if (reduced == alive) {
        return alive;
      }
      alive = reduced;
    } while (true);
  }

  private int[][][] transitions() {
    final int noLeft = 3 * mTarget.length;
    final int noAbove = 2 * mTarget.length;
    final int[][][] moves = new int[2 * (noLeft + 1)][noAbove + 1][];
    for (int edge = 0; edge <= 1; ++edge) {
      for (int left = 0; left <= noLeft; ++left) {
        final int a = left == noLeft ? -1 : left / 3;
        for (int above = 0; above <= noAbove; ++above) {
          final int b = above == noAbove ? -1 : above / 2;
          final int[] digits = new int[mTarget.length];
          int size = 0;
          for (int x = 0; x < mTarget.length; ++x) {
            if (contains(mAllowed, x) && (b < 0 || (x == mTarget[b]) == ((above & 1) != 0))) {
              final int done = a < 0 ? 0 : left % 3 - (x == mTarget[a] ? 1 : 0);
              final int pending = x - (a >= 0 && a == mTarget[x] ? 1 : 0) - (b >= 0 && b == mTarget[x] ? 1 : 0);
              if (done >= 0 && done <= 1 && pending >= 0 && pending <= 2 - edge) {
                digits[size++] = x | (done << 3) | (pending << 4);
              }
            }
          }
          moves[edge * (noLeft + 1) + left][above] = Arrays.copyOf(digits, size);
        }
      }
    }
    return moves;
  }

  private int color(final long row, final int col) {
    return (int) (row >>> (mBits * col)) & mDigitMask;
  }

  // Future rows need just the colors in this row and the number of matches
  // required below each cell. Reversing their order preserves the rectangular rule.
  private long profile(final long row, final long needs, final int width, final int needBits) {
    long reverse = 0;
    long reversedNeeds = 0;
    final int mask = (1 << needBits) - 1;
    for (int c = 0; c < width; ++c) {
      reverse = (reverse << mBits) | color(row, c);
      reversedNeeds = (reversedNeeds << needBits) | (needs >>> (needBits * c) & mask);
    }
    return Math.min(row | (needs << (mBits * width)), reverse | (reversedNeeds << (mBits * width)));
  }

  private static Z bottomCount(final Map<Long, Z> profiles, final int shift) {
    Z total = Z.ZERO;
    for (final Map.Entry<Long, Z> e : profiles.entrySet()) {
      if (e.getKey() >>> shift == 0) {
        total = total.add(e.getValue());
      }
    }
    return total;
  }

  private final class FollowerStrip extends MemorySequence {
    private final int mWidth;
    private final int mShift;
    private final long mRowMask;
    private final Map<Long, long[]> mFollowers = new HashMap<>();
    private Map<Long, Z> mRows;

    private FollowerStrip(final int width) {
      super(1);
      if (width > (Long.SIZE - 1) / (mBits + 1)) {
        throw new UnsupportedOperationException("Row profile exceeds representation");
      }
      mWidth = width;
      mShift = mBits * width;
      mRowMask = (1L << mShift) - 1;
    }

    private int needed(final long row, final long above, final int col, final int right) {
      final int x = color(row, col);
      final int wanted = mTarget[x];
      return x - (col > 0 && color(row, col - 1) == wanted ? 1 : 0)
        - (above >= 0 && color(above, col) == wanted ? 1 : 0)
        - (right == wanted ? 1 : 0);
    }

    private int extend(final DynamicLongArray out, final int len, final long above, final long required,
                       final long row, final long needs, final int col) {
      if (col == mWidth) {
        final int last = needed(row, above, col - 1, -1);
        if (last == 0 || last == 1) {
          out.set(len, profile(row, needs | ((long) last << (col - 1)), mWidth, 1));
          return len + 1;
        }
        return len;
      }
      final int upper = above < 0 ? -1 : color(above, col);
      final int match = upper < 0 ? -1 : mTarget[upper];
      final boolean requiredHere = (required & (1L << col)) != 0;
      final int horizontal = (col > 0 ? 1 : 0) + (col + 1 < mWidth ? 1 : 0);
      int n = len;
      for (int x = 0; x < mTarget.length; ++x) {
        if ((upper < 0 || (x == match) == requiredHere)
          && x <= horizontal + 1 + (upper == mTarget[x] ? 1 : 0)) {
          final int previous = col == 0 ? 0 : needed(row, above, col - 1, x);
          if (previous == 0 || previous == 1) {
            final long newNeeds = col == 0 ? 0 : needs | ((long) previous << (col - 1));
            n = extend(out, n, above, required, row | ((long) x << (mBits * col)), newNeeds, col + 1);
          }
        }
      }
      return n;
    }

    @Override
    protected Z computeNext() {
      final DynamicLongArray scratch = new DynamicLongArray();
      final Map<Long, Z> next = new HashMap<>();
      if (mRows == null) {
        final int n = extend(scratch, 0, -1, 0, 0, 0, 0);
        for (int j = 0; j < n; ++j) {
          next.merge(scratch.get(j), Z.ONE, Z::add);
        }
      } else {
        for (final Map.Entry<Long, Z> e : mRows.entrySet()) {
          final long key = e.getKey();
          long[] edges = mFollowers.get(key);
          if (edges == null) {
            final int len = extend(scratch, 0, key & mRowMask, key >>> mShift, 0, 0, 0);
            edges = new long[len];
            for (int j = 0; j < len; ++j) {
              edges[j] = scratch.get(j);
            }
            mFollowers.put(key, edges);
          }
          for (final long to : edges) {
            next.merge(to, e.getValue(), Z::add);
          }
        }
      }
      mRows = next;
      return bottomCount(next, mShift);
    }
  }

  private final class MiddleStrip extends MemorySequence {
    private final int mWidth;
    private final int mDigitBits = mBits + 1;
    private final int mMask = (1 << mDigitBits) - 1;
    private final int mSpan;
    private final long mBody;
    private PackedProfileCounts mOpen;
    private int mHeight;

    private MiddleStrip(final int width) {
      super(1);
      mWidth = width;
      mSpan = mDigitBits * width;
      mBody = (1L << mSpan) - 1;
    }

    private long reverse(final long key) {
      long result = 0;
      for (int col = 0, shift = 0; col < mWidth; ++col, shift += mDigitBits) {
        result = (result << mDigitBits) | ((key >>> shift) & mMask);
      }
      return result;
    }

    private int entry(final long key, final int shift) {
      return (int) (key >>> (shift + 1)) & mDigitMask;
    }

    private long complement(final long key) {
      long result = key;
      for (int col = 0, shift = 0; col < mWidth; ++col, shift += mDigitBits) {
        final int x = entry(key, shift);
        final int want = mTarget[x];
        final int need = x - (col > 0 && entry(key, shift - mDigitBits) == want ? 1 : 0)
          - (col + 1 < mWidth && entry(key, shift + mDigitBits) == want ? 1 : 0);
        // The upward demand is the part of the deficit not demanded downward.
        // Deficit 1 exchanges 0 and 1; deficits 0 and 2 leave the bit alone.
        if (need == 1) {
          result ^= 1L << shift;
        }
      }
      return Math.min(result, reverse(result));
    }

    private PackedProfileCounts extend(final PackedProfileCounts from) {
      PackedProfileCounts prior = new PackedProfileCounts();
      if (from == null) {
        prior.add(0, 1, null);
      } else {
        for (int k = 0; k < from.capacity(); ++k) {
          final long count = from.count(k);
          if (count != 0) {
            final long key = from.key(k);
            final Z large = count < 0 ? from.large(key) : null;
            prior.add(key, count, large);
            final long reflected = reverse(key);
            if (reflected != key) {
              prior.add(reflected, count, large);
            }
          }
        }
      }
      for (int col = 0, shift = 0; col < mWidth; ++col, shift += mDigitBits) {
        final boolean last = col == mWidth - 1;
        final int edgeBase = last ? 3 * mTarget.length + 1 : 0;
        final long clear = mBody ^ ((long) mMask << shift);
        final int needShift = last ? shift : mSpan;
        final PackedProfileCounts next = new PackedProfileCounts();
        for (int k = 0; k < prior.capacity(); ++k) {
          final long count = prior.count(k);
          if (count != 0) {
            final long key = prior.key(k);
            final int left = col == 0 ? 3 * mTarget.length : 3 * entry(key, shift - mDigitBits) + (int) (key >>> mSpan);
            final int above = from == null ? 2 * mTarget.length : (int) (key >>> shift) & mMask;
            final long base = key & clear;
            final Z large = count < 0 ? prior.large(key) : null;
            for (final int digit : mTransitions[edgeBase + left][above]) {
              final long done = col == 0 ? 0 : (long) ((digit >>> 3) & 1) << (shift - mDigitBits);
              final long to = base | done | ((long) (digit & 7) << (shift + 1)) | ((long) (digit >>> 4) << needShift);
              // Keep the weight for one representative, not the sum over its orbit.
              if (!last || to <= reverse(to)) {
                next.add(to, count, large);
              }
            }
          }
        }
        prior = next;
      }
      return prior;
    }

    private Z glue(final PackedProfileCounts upper, final PackedProfileCounts lower) {
      Z total = Z.ZERO;
      for (int k = 0; k < upper.capacity(); ++k) {
        final long count = upper.count(k);
        if (count != 0) {
          final long key = upper.key(k);
          final Z other = lower.get(complement(key));
          if (!other.isZero()) {
            final Z ways = other.multiply(count < 0 ? upper.large(key) : Z.valueOf(count));
            total = total.add(reverse(key) == key ? ways : ways.multiply2());
          }
        }
      }
      return total;
    }

    private Z square() {
      PackedProfileCounts previous = null;
      PackedProfileCounts current = null;
      for (int h = 0; h <= mWidth / 2; ++h) {
        previous = current;
        current = extend(current);
      }
      return glue((mWidth & 1) == 0 ? previous : current, current);
    }

    @Override
    protected Z computeNext() {
      if (mOpen == null) {
        mOpen = extend(null);
      }
      if ((++mHeight & 1) != 0) {
        return glue(mOpen, mOpen);
      }
      // Opposite halves overlap at one row. The even case adds one open layer.
      final PackedProfileCounts below = extend(mOpen);
      final Z total = glue(mOpen, below);
      mOpen = below;
      return total;
    }
  }

  private final class WideStrip extends MemorySequence {
    private final char[] mRow;
    private Map<String, Z> mRows;

    private WideStrip(final int width) {
      super(1);
      mRow = new char[width];
    }

    private int needed(final String above, final int col, final int right) {
      final int x = mRow[col] >>> 1;
      final int wanted = mTarget[x];
      return x - (col > 0 && mRow[col - 1] >>> 1 == wanted ? 1 : 0)
        - (above != null && above.charAt(col) >>> 1 == wanted ? 1 : 0)
        - (right == wanted ? 1 : 0);
    }

    private void extend(final Map<String, Z> next, final String above, final Z weight, final int col) {
      if (col == mRow.length) {
        final int last = needed(above, col - 1, -1);
        if (last == 0 || last == 1) {
          mRow[col - 1] = (char) (mRow[col - 1] & ~1 | last);
          next.merge(new String(mRow), weight, Z::add);
        }
        return;
      }
      final int upper = above == null ? -1 : above.charAt(col) >>> 1;
      final int horizontal = (col > 0 ? 1 : 0) + (col + 1 < mRow.length ? 1 : 0);
      for (int x = 0; x < mTarget.length && x <= horizontal + 2; ++x) {
        if ((upper < 0 || (x == mTarget[upper]) == ((above.charAt(col) & 1) != 0))
          && x <= horizontal + 1 + (upper == mTarget[x] ? 1 : 0)) {
          final int previous = col == 0 ? 0 : needed(above, col - 1, x);
          if (previous == 0 || previous == 1) {
            if (col > 0) {
              mRow[col - 1] = (char) (mRow[col - 1] & ~1 | previous);
            }
            mRow[col] = (char) (x << 1);
            extend(next, above, weight, col + 1);
          }
        }
      }
    }

    @Override
    protected Z computeNext() {
      final Map<String, Z> next = new HashMap<>();
      if (mRows == null) {
        extend(next, null, Z.ONE, 0);
      } else {
        mRows.forEach((key, weight) -> extend(next, key, weight, 0));
      }
      mRows = next;
      Z total = Z.ZERO;
      for (final Map.Entry<String, Z> e : next.entrySet()) {
        final String row = e.getKey();
        int c = 0;
        while (c < mRow.length && (row.charAt(c) & 1) == 0) {
          ++c;
        }
        if (c == mRow.length) {
          total = total.add(e.getValue());
        }
      }
      return total;
    }
  }

  private boolean middleFits(final int width) {
    return width <= (Long.SIZE - 3) / (mBits + 1);
  }

  private MemorySequence strip(final int width) {
    if (middleFits(width)) {
      return new MiddleStrip(width);
    }
    return width <= (Long.SIZE - 1) / (mBits + 1) ? new FollowerStrip(width) : wideStrip(width);
  }

  MemorySequence wideStrip(final int width) {
    return new WideStrip(width);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (n == 0 || k == 0) {
      return Z.ONE;
    }
    if (mAllowed == 1) {
      return mTarget[0] != 0 || n == 1 && k == 1 ? Z.ONE : Z.ZERO;
    }
    return mStrips.computeIfAbsent(Math.min(n, k), this::strip).a(Math.max(n, k));
  }

  /**
   * Count squares without keeping previous widths' frontiers.
   * @param n side length
   * @return the number of grids
   */
  public Z square(final long n) {
    final int side = Math.toIntExact(n);
    return side == 0 || mAllowed == 1 || !middleFits(side) ? matrixElement(side, side) : new MiddleStrip(side).square();
  }
}

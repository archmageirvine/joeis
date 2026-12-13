package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.LongStream;

import irvine.math.z.Z;

/**
 * Frontier enumeration of McKenna's zipping motifs (A350148), using his perimeter theorem.
 * @author Gregory Morse
 */
public final class FibbinaryMotifs {

  private static final int EMPTY = 0;
  private static final int OPEN = 1;
  private static final int CLOSE = 2;
  private static final int FULL = 3;
  private static final int BOTTOM = 0;
  private static final int RIGHT = 1;

  private FibbinaryMotifs() {
  }

  private static Z unsigned(final long n) {
    return n < 0 ? Z.valueOf(n & Long.MAX_VALUE).setBit(63) : Z.valueOf(n);
  }

  private static final class Layer {
    private static final int INITIAL = 64;
    private int[] mBuckets = new int[INITIAL];
    private long[] mStates = new long[INITIAL];
    private long[] mValues = new long[INITIAL];
    private long[] mUpper;
    // Keep the common case unboxed, but allow carries past 128 bits.
    private final Map<Long, Z> mExtra = new HashMap<>();
    private int mSize = 0;

    private static int hash(final long n) {
      final long v = (n ^ (n >>> 28)) * 0xC2B2AE3D27D4EB4FL;
      return (int) (v ^ (v >>> 32));
    }

    private int slot(final long state) {
      final int mask = mBuckets.length - 1;
      int k = hash(state) & mask;
      while (mBuckets[k] != 0 && mStates[mBuckets[k] - 1] != state) {
        k = (k + 1) & mask;
      }
      return k;
    }

    private void expand() {
      mBuckets = new int[Math.multiplyExact(mBuckets.length, 2)];
      for (int k = 0; k < mSize; ++k) {
        mBuckets[slot(mStates[k])] = k + 1;
      }
    }

    private void upper(final int index, final long value) {
      if (mUpper == null && value != 0) {
        mUpper = new long[mStates.length];
      }
      if (mUpper != null) {
        mUpper[index] = value;
      }
    }

    private void add(final long state, final long low, final long high, final Z extra) {
      int k = slot(state);
      if (mBuckets[k] == 0) {
        if (4L * mSize >= 3L * mBuckets.length) {
          expand();
          k = slot(state);
        }
        if (mSize == mStates.length) {
          final int size = Math.addExact(mSize, mSize / 3);
          mStates = Arrays.copyOf(mStates, size);
          mValues = Arrays.copyOf(mValues, size);
          if (mUpper != null) {
            mUpper = Arrays.copyOf(mUpper, size);
          }
        }
        mStates[mSize] = state;
        mValues[mSize] = low;
        upper(mSize, high);
        if (extra != null) {
          mExtra.put(state, extra);
        }
        mBuckets[k] = ++mSize;
        return;
      }
      final int index = mBuckets[k] - 1;
      final long before = mValues[index];
      final long sum = before + low;
      mValues[index] = sum;
      final boolean carry = Long.compareUnsigned(sum, before) < 0;
      if (carry || high != 0) {
        final long oldHigh = mUpper == null ? 0 : mUpper[index];
        long newHigh = oldHigh + high;
        boolean overflow = Long.compareUnsigned(newHigh, oldHigh) < 0;
        if (carry) {
          overflow |= ++newHigh == 0;
        }
        upper(index, newHigh);
        if (overflow) {
          mExtra.merge(state, Z.ONE, Z::add);
        }
      }
      if (extra != null) {
        mExtra.merge(state, extra, Z::add);
      }
    }

    private void clear() {
      Arrays.fill(mBuckets, 0);
      mExtra.clear();
      mSize = 0;
    }

    private Z total() {
      Z res = Z.ZERO;
      for (int i = 0; i < mSize; ++i) {
        res = res.add(unsigned(mValues[i]));
        if (mUpper != null) {
          res = res.add(unsigned(mUpper[i]).shiftLeft(64));
        }
        final Z hi = mExtra.get(mStates[i]);
        if (hi != null) {
          res = res.add(hi.shiftLeft(128));
        }
      }
      return res;
    }
  }

  /**
   * Return the reduced boundary for this width and mode.
   */
  public static int[] boundary(final int width, final long mode) {
    return ZippingPerimeter.verifiedChoices(width, mode);
  }

  private static int code(final long state, final int pos) {
    return (int) (state >>> (2 * pos)) & 3;
  }

  private static long put(final long state, final int pos, final int code) {
    final int shift = 2 * pos;
    return (state & ~(3L << shift)) | ((long) code << shift);
  }

  private static long pair(final long state, final int i, final int j) {
    return put(put(state, Math.min(i, j), OPEN), Math.max(i, j), CLOSE);
  }

  private static int partner(final long state, final int pos, final int type) {
    final int direction = type == OPEN ? 1 : -1;
    final int closing = type ^ 3;
    int balance = 1;
    for (int j = pos + direction; ; j += direction) {
      final int token = code(state, j);
      if (token == type) {
        ++balance;
      } else if (token == closing && --balance == 0) {
        return j;
      }
    }
  }

  private static long join(final long state, final int left, final int right, final boolean last) {
    final int a = code(state, left);
    final int b = code(state, right);
    if (a == FULL || b == FULL) {
      return -1;
    }
    if (a == EMPTY && b == EMPTY) {
      return pair(state, left, right);
    }
    if (a == EMPTY) {
      return pair(put(state, right, FULL), left, partner(state, right, b));
    }
    final int p = partner(state, left, a);
    if (b == EMPTY) {
      return pair(put(state, left, FULL), p, right);
    }
    final long full = put(put(state, left, FULL), right, FULL);
    return p == right ? last ? full : -1 : pair(full, p, partner(state, right, b));
  }

  private static boolean finalDegree(final int degree, final boolean boundary) {
    return degree == FULL || boundary && degree == EMPTY;
  }

  private static boolean hasEnds(final long state) {
    return ((state ^ (state >>> 1)) & 0x5555555555555555L) != 0;
  }

  private static void cell(final Layer from, final Layer to, final int allowed,
                           final int x, final int y, final int width) {
    final int old = x + 1;
    final boolean leftBoundary = x == 0 || y == 0;
    final boolean rightBoundary = x == width - 1;
    final boolean last = rightBoundary && y == width - 1;
    final boolean overflow = !from.mExtra.isEmpty();
    for (int k = 0; k < from.mSize; ++k) {
      final long key = from.mStates[k];
      // Insert the leftmost vertex of the next row at the start of the row.
      final long state = x == 0 ? key << 2 : key;
      final int degree = code(state, old);
      final boolean canDrop = finalDegree(degree, leftBoundary);
      final int choices = allowed & (canDrop ? 6 : degree == EMPTY || degree == FULL ? 0 : 9);
      if (choices == 0) {
        continue;
      }
      final Z extra = overflow ? from.mExtra.get(key) : null;
      final long high = from.mUpper == null ? 0 : from.mUpper[k];
      for (int options = choices; options != 0; options &= options - 1) {
        final int edge = Integer.numberOfTrailingZeros(options);
        final long dest;
        if (canDrop) {
          // Right and top touch the fresh vertex, in the slot vacated by old.
          dest = join(put(state, old, EMPTY), old, edge == RIGHT ? old + 1 : old - 1, last);
        } else {
          // Bottom and left use old; the new vertex is initially empty.
          final long joined = join(state, old, edge == BOTTOM ? old + 1 : old - 1, last);
          dest = joined < 0 ? -1 : put(joined, old, EMPTY);
        }
        if (dest < 0 || rightBoundary && !finalDegree(code(dest, old + 1), true)
            || last && hasEnds(dest)) {
          continue;
        }
        // A second claim of the same edge would raise a degree above two
        // or connect endpoints of the very same strand (a premature loop).
        to.add(rightBoundary ? put(dest, old + 1, EMPTY) : dest, from.mValues[k], high, extra);
      }
    }
  }

  /**
   * Count the contributions of this boundary mode.
   */
  public static Z oneMode(final int width, final long mode) {
    return oneMode(width, mode, false);
  }

  /**
   * Count the contributions of this boundary mode.
   */
  public static Z oneMode(final int width, final long mode, final boolean verbose) {
    if (width > 29) {
      throw new UnsupportedOperationException("Frontier does not fit in one word");
    }
    final int[] allowed = boundary(width, mode);
    Layer current = new Layer();
    Layer next = new Layer();
    // Closing a-b by an outside edge lets every lattice point obey the
    // same degree condition. No component is permitted to close early.
    current.add(pair(0, 0, width), 1, 0, null);
    int peak = 1;
    for (int y = 0; y < width; ++y) {
      for (int x = 0; x < width; ++x) {
        next.clear();
        cell(current, next, allowed[y * width + x], x, y, width);
        final Layer tmp = current;
        current = next;
        next = tmp;
        peak = Math.max(peak, current.mSize);
      }
      if (verbose) {
        System.out.printf("width=%d mode=%s row=%d states=%d peak=%d%n", width,
          Long.toBinaryString(mode), y + 1, current.mSize, peak);
      }
    }
    return current.total();
  }

  /**
   * Return the possible boundary mode encodings.
   */
  public static long[] modeWords(final int n) {
    if (n < 2 || n > 14) {
      throw new UnsupportedOperationException("No packed frontier for this order");
    }
    // The first two bits and the bit preceding the center are zero; the
    // center is one. The free prefix bits form a binary word without 11.
    return LongStream.range(0, 1L << Math.max(0, n - 3))
      .filter(word -> (word & (word >>> 1)) == 0)
      .map(word -> (1L << n) | (word << 2))
      .toArray();
  }

  /**
   * Return the exact count.
   */
  public static Z count(final int n) {
    if (n <= 1) {
      // The order-one identity is admitted; order three has no zipping mode.
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    Z total = Z.ZERO;
    for (final long mode : modeWords(n)) {
      total = total.add(oneMode(2 * n + 1, mode));
    }
    return total;
  }
}

package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;

/**
 * Counts bounded matrices of row sum 4 by matching two half-matrices
 * at their complementary column sums.
 * @author Gregory Morse
 */
public class HalfMatrixMargin extends Sequence1 {

  private static final long BYTE_ONES = 0x0101010101010101L;
  private static final long BYTE_HIGH_BITS = BYTE_ONES << 7;
  private static final int DIGIT_MASK = (1 << Z.BASE_BITS) - 1;
  private static final int[] FACTORIAL = {1, 1, 2, 6, 24, 120, 720, 5040};

  private final int mBound;
  private final int mRowsPerStep;
  private final int mWidth;
  private final int mColumnPerStep;
  private final int mBlock;
  private final long mOrderMask;
  private final long[] mRows;
  private final int mRowBits;
  private int mN;
  private int mEnd;
  private Z[] mBlockTerms;

  /**
   * Construct the sequence.
   * @param bound maximum entry
   * @param rowsPerStep number of rows per unit of the sequence index
   * @param width number of columns
   */
  protected HalfMatrixMargin(final int bound, final int rowsPerStep, final int width) {
    if (bound < 2 || bound > 4 || rowsPerStep < 2 || width < 5 || width > 7 || 4L * rowsPerStep % width != 0) {
      throw new IllegalArgumentException();
    }
    mBound = bound;
    mRowsPerStep = rowsPerStep;
    mWidth = width;
    mColumnPerStep = 4 * rowsPerStep / width;
    mBlock = width == 7 ? 2 : 4;
    mOrderMask = BYTE_HIGH_BITS >>> (8 * (9 - width));
    final List<Long> rows = new ArrayList<>();
    rows(rows, 0, 4, 0);
    mRows = rows.stream().mapToLong(Long::longValue).toArray();
    mRowBits = Integer.SIZE - Integer.numberOfLeadingZeros(mRows.length - 1);
  }

  private void rows(final List<Long> rows, final int column, final int left, final long key) {
    if (column == mWidth) {
      if (left == 0) {
        rows.add(key);
      }
    } else {
      for (int i = 0; i <= Math.min(left, mBound); ++i) {
        rows(rows, column + 1, left - i, key | ((long) i << (8 * column)));
      }
    }
  }

  // A state stores an ascending tuple of partial column sums in successive low bytes.
  private long sort(final long key) {
    if (((((key >>> 8) | BYTE_HIGH_BITS) - key) & mOrderMask) == mOrderMask) {
      return key;
    }
    long sorted = key & 0xFF;
    for (int i = 8; i < 8 * mWidth; i += 8) {
      final long b = (key >>> i) & 0xFF;
      int j = i;
      while (j > 0 && ((sorted >>> (j - 8)) & 0xFF) > b) {
        j -= 8;
      }
      final long low = (1L << j) - 1;
      sorted = (sorted & low) | (b << j) | ((sorted & ~low) << 8);
    }
    return sorted;
  }

  private static int hash(final long key) {
    final long h = (key ^ (key >>> 33)) * 0xFF51AFD7ED558CCDL;
    return (int) (h ^ (h >>> 33));
  }

  private static final class Layer {
    private final int mDigits;
    private long[] mKeys;
    private int[] mCounts;
    private int[] mIndex;
    private int mSize;

    private Layer(final int digits, final int estimate) {
      mDigits = digits;
      mKeys = new long[estimate];
      mCounts = new int[Math.multiplyExact(estimate, digits)];
      mIndex = new int[Integer.highestOneBit(estimate) << 2];
    }

    private int slot(final long key) {
      final int mask = mIndex.length - 1;
      int h = hash(key) & mask;
      while (mIndex[h] != 0 && mKeys[mIndex[h] - 1] != key) {
        h = (h + 1) & mask;
      }
      return h;
    }

    private int put(final long key) {
      int h = slot(key);
      if (mIndex[h] != 0) {
        return mIndex[h] - 1;
      }
      if (2 * mSize >= mIndex.length) {
        mIndex = new int[mIndex.length << 1];
        for (int i = 0; i < mSize; ++i) {
          mIndex[slot(mKeys[i])] = i + 1;
        }
        h = slot(key);
      }
      if (mSize == mKeys.length) {
        final int capacity = Math.addExact(mSize, 1 + mSize / 2);
        mKeys = Arrays.copyOf(mKeys, capacity);
        mCounts = Arrays.copyOf(mCounts, Math.multiplyExact(capacity, mDigits));
      }
      mKeys[mSize] = key;
      mIndex[h] = ++mSize;
      return mSize - 1;
    }

    private void add(final long key, final Layer prev, final int from) {
      final int to = mDigits * put(key);
      int carry = 0;
      for (int i = 0; i < prev.mDigits; ++i) {
        final int sum = mCounts[to + i] + prev.mCounts[from + i] + carry;
        mCounts[to + i] = sum & DIGIT_MASK;
        carry = sum >>> Z.BASE_BITS;
      }
      for (int i = prev.mDigits; carry != 0; ++i) {
        final int sum = mCounts[to + i] + carry;
        mCounts[to + i] = sum & DIGIT_MASK;
        carry = sum >>> Z.BASE_BITS;
      }
    }

    private Z count(final int index) {
      final int start = index * mDigits;
      int len = mDigits;
      while (len > 0 && mCounts[start + len - 1] == 0) {
        --len;
      }
      return new Z(Arrays.copyOfRange(mCounts, start, start + len), len);
    }
  }

  private Layer extend(final Layer prev, final int height, final long capMask) {
    // All coefficients are at most (number of possible rows)^height.
    final Layer next = new Layer(1 + height * mRowBits / Z.BASE_BITS, prev.mSize + prev.mSize / 4 + 8);
    for (int i = 0; i < prev.mSize; ++i) {
      final long key = prev.mKeys[i];
      final int from = i * prev.mDigits;
      for (final long row : mRows) {
        final long candidate = key + row;
        if (((candidate + capMask) & BYTE_HIGH_BITS) == 0) {
          // Each labelled row is counted once for every partial matrix.
          next.add(sort(candidate), prev, from);
        }
      }
    }
    return next;
  }

  private int stabilizer(final long key) {
    int prod = 1;
    int run = 1;
    for (int j = 8; j < 8 * mWidth; j += 8) {
      if (((key >>> (j - 8)) & 0xFF) == ((key >>> j) & 0xFF)) {
        ++run;
      } else {
        prod *= FACTORIAL[run];
        run = 1;
      }
    }
    return prod * FACTORIAL[run];
  }

  private Z match(final Layer lhs, final Layer rhs, final int columnSum) {
    final long all = (BYTE_ONES >>> (8 * (8 - mWidth))) * columnSum;
    Z scaled = Z.ZERO;
    for (int i = 0; i < lhs.mSize; ++i) {
      final long key = lhs.mKeys[i];
      if ((key >>> (8 * (mWidth - 1))) <= columnSum) {
        // Complementing reverses the order. The orbit sizes of both keys agree.
        final long other = Long.reverseBytes(all - key) >>> (8 * (8 - mWidth));
        final int j = rhs.mIndex[rhs.slot(other)] - 1;
        if (j >= 0) {
          // The product of orbit totals must be divided by the orbit size.
          scaled = scaled.add(lhs.count(i).multiply(rhs.count(j)).multiply(stabilizer(key)));
        }
      }
    }
    return scaled.divide(FACTORIAL[mWidth]);
  }

  private void block(final int from, final int to) {
    mBlockTerms = new Z[to - from + 1];
    final long capMask = (127L - to * mColumnPerStep) * BYTE_ONES;
    Layer prev;
    Layer cur = new Layer(1, 1);
    cur.mCounts[cur.put(0)] = 1;
    int height = 0;
    for (int n = from; n <= to; ++n) {
      final int half = (n * mRowsPerStep + 1) / 2;
      prev = cur;
      while (height < half) {
        prev = cur;
        cur = extend(cur, ++height, capMask);
      }
      mBlockTerms[n - from] = match((n * mRowsPerStep & 1) == 0 ? cur : prev, cur, n * mColumnPerStep);
    }
    mEnd = to;
  }

  @Override
  public Z next() {
    ++mN;
    // Leave room for a candidate row before packing column sums into seven-bit lanes.
    if (mN > 123 / mColumnPerStep) {
      return UniformMarginMatrix.count(mN * mRowsPerStep, mWidth, 4, mN * mColumnPerStep, mBound);
    }
    if (mN > mEnd) {
      block(mN, Math.min(mN + mBlock - 1, 123 / mColumnPerStep));
    }
    return mBlockTerms[mBlockTerms.length - 1 - (mEnd - mN)];
  }
}

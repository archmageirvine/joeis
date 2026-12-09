package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;

/**
 * Counts modular prefix-sum arrays by retaining the common portion of successive strips.
 * @author Gregory Morse
 */
public class ResiduePrefixSumStrip extends ResiduePrefixSumArray {

  private final int mModulus;
  private final int[] mShifts;
  private final int mBits;
  private final long mMask;
  private Scan mScan = null;

  /**
   * Construct the array of strip counts.
   * @param modulus number of residues
   * @param shifts forbidden shifts for west, north, northwest, and optionally northeast
   */
  public ResiduePrefixSumStrip(final int modulus, final int... shifts) {
    super(1, 1, 1, modulus, shifts);
    if (shifts.length < 3) {
      throw new IllegalArgumentException();
    }
    mModulus = modulus;
    mShifts = shifts.clone();
    mBits = Integer.SIZE - Integer.numberOfLeadingZeros(modulus - 1);
    mMask = (1L << mBits) - 1;
  }

  // Dense iteration over the occupied keys; the hash array stores indices,
  // not counts. Keep ordinary sums as longs and promote only on overflow.
  private static final class Layer {
    private long[] mKeys = new long[8];
    private long[] mSmall = new long[mKeys.length];
    private int[] mSlots = new int[2 * mKeys.length];
    private Z[] mLarge = null;
    private int mSize = 0;

    private int slot(final long key) {
      long h = key ^ (key >>> 33);
      h *= 0xff51afd7ed558ccdL;
      h ^= h >>> 33;
      final int mask = mSlots.length - 1;
      int pos = (int) h & mask;
      while (mSlots[pos] != 0 && mKeys[mSlots[pos] - 1] != key) {
        pos = (pos + 1) & mask;
      }
      return pos;
    }

    private int index(final long key) {
      int pos = slot(key);
      if (mSlots[pos] != 0) {
        return mSlots[pos] - 1;
      }
      if (mSize == mKeys.length) {
        final int length = Math.multiplyExact(mSize, 2);
        mKeys = Arrays.copyOf(mKeys, length);
        mSmall = Arrays.copyOf(mSmall, length);
        if (mLarge != null) {
          mLarge = Arrays.copyOf(mLarge, length);
        }
        mSlots = new int[Math.multiplyExact(length, 2)];
        for (int k = 0; k < mSize; ++k) {
          mSlots[slot(mKeys[k])] = k + 1;
        }
        pos = slot(key);
      }
      mKeys[mSize] = key;
      mSmall[mSize] = 0;
      mSlots[pos] = mSize + 1;
      return mSize++;
    }

    private void clear() {
      Arrays.fill(mSlots, 0);
      if (mLarge != null) {
        Arrays.fill(mLarge, 0, mSize, null);
      }
      mSize = 0;
    }

    private Z large(final int at) {
      return mLarge == null ? null : mLarge[at];
    }

    private void add(final long key, final Layer counts, final int from) {
      final int to = index(key);
      final long sum = mSmall[to] + counts.mSmall[from];
      final Z old = large(to);
      final Z increment = counts.large(from);
      if (sum >= 0 && old == null && increment == null) {
        mSmall[to] = sum;
      } else {
        if (mLarge == null) {
          mLarge = new Z[mSmall.length];
        }
        mLarge[to] = (old == null ? Z.valueOf(mSmall[to]) : old)
          .add(increment == null ? Z.valueOf(counts.mSmall[from]) : increment);
      }
    }

    private Z total() {
      Z total = Z.ZERO;
      long partial = 0;
      for (int i = 0; i < mSize; ++i) {
        final Z value = large(i);
        if (value != null) {
          total = total.add(value);
        } else {
          final long sum = partial + mSmall[i];
          if (sum >= 0) {
            partial = sum;
          } else {
            total = total.add(partial);
            partial = mSmall[i];
          }
        }
      }
      return total.add(partial);
    }
  }

  private final class Scan {
    private final int mWidth;
    private final boolean mTranspose;
    private final boolean mSkew;
    private final int[] mOffsets;
    private final List<Z> mTotals = new ArrayList<>();
    private final int[] mPlaces = new int[mShifts.length];
    private final boolean[] mLast = new boolean[mShifts.length];
    private final int[] mValues = new int[mShifts.length];
    private Layer mPrefix = new Layer();
    private Layer mScratch = new Layer();
    private final Layer mTail = new Layer();

    private Scan(final int width, final boolean transpose, final boolean skew) {
      mWidth = width;
      mTranspose = transpose;
      mSkew = skew;
      mOffsets = mShifts.clone();
      if (transpose) {
        mOffsets[0] = mShifts[1];
        mOffsets[1] = mShifts[0];
      }
      mPrefix.mSmall[mPrefix.index(0)] = 1;
      mTotals.add(Z.ONE);
    }

    private void advance(final Layer counts, final Layer next) {
      next.clear();
      long clear = 0;
      for (final int place : mPlaces) {
        clear |= mMask << place;
      }
      for (int k = 0; k < counts.mSize; ++k) {
        final long state = counts.mKeys[k];
        int banned = 0;
        for (int d = 0; d < mPlaces.length; ++d) {
          mValues[d] = (int) (state >>> mPlaces[d] & mMask);
          banned |= 1 << (mValues[d] + mOffsets[d]) % mModulus;
        }
        for (int x = 0; x < mModulus; ++x) {
          if ((banned & (1 << x)) == 0) {
            long after = state & ~clear;
            for (int d = 0; d < mPlaces.length; ++d) {
              if (!mLast[d]) {
                after |= (long) ((mValues[d] + x) % mModulus) << mPlaces[d];
              }
            }
            next.add(after, counts, k);
          }
        }
      }
    }

    private void extendPrefix() {
      advance(mPrefix, mScratch);
      final Layer old = mPrefix;
      mPrefix = mScratch;
      mScratch = old;
    }

    private void row(final int r) {
      for (int c = 0; c < mWidth; ++c) {
        mPlaces[1] = (1 + c) * mBits;
        mPlaces[2] = (1 + mWidth + Math.floorMod(c - r, mWidth)) * mBits;
        mLast[0] = c + 1 == mWidth;
        mLast[2] = mLast[0];
        if (mPlaces.length == 4) {
          mPlaces[3] = (1 + 2 * mWidth + (c + r) % mWidth) * mBits;
          mLast[3] = c == 0;
        }
        extendPrefix();
      }
    }

    private Layer antidiagonal(final Layer prefix, final int t, final int first, final int last, final boolean clipped) {
      Layer counts = prefix;
      for (int r = first; r <= last; ++r) {
        final int c = t - r;
        mPlaces[0] = r * mBits;
        mPlaces[1] = (mWidth + c % mWidth) * mBits;
        mPlaces[2] = (2 * mWidth + Math.floorMod(c - r, 2 * mWidth)) * mBits;
        mPlaces[3] = 4 * mWidth * mBits;
        mLast[1] = r + 1 == mWidth;
        mLast[2] = mLast[1];
        mLast[3] = r == last;
        if (clipped) {
          // Do not change the complete prefix while evaluating the end of one rectangle.
          final Layer next = counts == mScratch ? mTail : mScratch;
          advance(counts, next);
          counts = next;
        } else {
          extendPrefix();
          counts = mPrefix;
        }
      }
      return counts;
    }

    private void extend() {
      final int t = mTotals.size() - 1;
      Layer counts;
      if (mSkew) {
        // The clipped tail depends on the longer dimension, so only
        // the complete antidiagonals are retained for the next term.
        counts = antidiagonal(mPrefix, t, 0, Math.min(mWidth - 1, t), false);
        final int length = t + 1;
        for (int k = length; k < length + mWidth - 1; ++k) {
          counts = antidiagonal(counts, k, k - length + 1, Math.min(mWidth - 1, k), true);
        }
      } else {
        row(t);
        counts = mPrefix;
      }
      mTotals.add(counts.total());
    }

    private Z count(final int length) {
      while (mTotals.size() <= length) {
        extend();
      }
      return mTotals.get(length);
    }
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    if (i == 0 || j == 0) {
      return Z.ONE;
    }
    final int width = Math.min(i, j);
    final boolean skew = i < j && mShifts.length == 4;
    final boolean transpose = i < j && !skew;
    final long slots = 1L + (skew ? 4 : mShifts.length - 1) * (long) width;
    if (slots * mBits > Long.SIZE) {
      return super.matrixElement(i, j);
    }
    if (mScan == null || mScan.mWidth != width || mScan.mTranspose != transpose || mScan.mSkew != skew) {
      mScan = new Scan(width, transpose, skew);
    }
    return mScan.count(Math.max(i, j));
  }
}

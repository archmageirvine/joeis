package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Dense transfer for avoidance of horizontal and vertical prefix sums.
 * @author Gregory Morse
 */
final class OrthogonalPrefixTransfer {

  private static final int MAX_STATES = 2000000;

  private static final class Counts {
    private final long[] mLow;
    private long[] mHigh;
    private Z[] mLarge;

    Counts(final int size) {
      mLow = new long[size];
    }

    void clear() {
      Arrays.fill(mLow, 0);
      if (mHigh != null) {
        Arrays.fill(mHigh, 0);
      }
      if (mLarge != null) {
        Arrays.fill(mLarge, null);
      }
    }

    private static Z unsigned(final long value) {
      return value >= 0 ? Z.valueOf(value) : Z.valueOf(value & Long.MAX_VALUE).setBit(63);
    }

    private static Z limbs(final long low, final long high) {
      return high == 0 ? unsigned(low) : unsigned(high).shiftLeft(64).add(unsigned(low));
    }

    void add(final int index, final long low, final long high, final Z big) {
      if (big == null && large(index) == null) {
        final long oldLow = mLow[index];
        final long oldHigh = high(index);
        final long sumLow = oldLow + low;
        final long sumHigh = oldHigh + high;
        final boolean carry = Long.compareUnsigned(sumLow, oldLow) < 0;
        if (Long.compareUnsigned(sumHigh, oldHigh) >= 0 && (!carry || sumHigh != -1)) {
          mLow[index] = sumLow;
          final long top = carry ? sumHigh + 1 : sumHigh;
          if (top != 0 && mHigh == null) {
            mHigh = new long[mLow.length];
          }
          if (mHigh != null) {
            mHigh[index] = top;
          }
          return;
        }
      }
      if (mLarge == null) {
        mLarge = new Z[mLow.length];
      }
      final Z previous = value(index);
      mLarge[index] = previous.add(big == null ? limbs(low, high) : big);
    }

    long high(final int index) {
      return mHigh == null ? 0 : mHigh[index];
    }

    Z large(final int index) {
      return mLarge == null ? null : mLarge[index];
    }

    Z value(final int index) {
      final Z big = large(index);
      return big == null ? limbs(mLow[index], high(index)) : big;
    }
  }

  private final int mQ;
  private final int mSize;
  private final int[] mPlace;
  private final int[][][] mDeltas;
  private Counts mCurrent;
  private Counts mScratch;

  private OrthogonalPrefixTransfer(final int width, final int q, final int left, final int above, final int size) {
    mQ = q;
    mSize = size;
    mPlace = new int[width];
    mDeltas = new int[width][q * q][];
    int place = q;
    for (int c = 0; c < width; ++c) {
      mPlace[c] = place;
      for (int u = 0; u < q; ++u) {
        for (int l = 0; l < q; ++l) {
          final int[] delta = new int[q];
          int choices = 0;
          for (int x = 0; x < q; ++x) {
            if (x != (l + left) % q && x != (u + above) % q) {
              delta[choices++] = ((l + x) % q - l) + ((u + x) % q - u) * place;
            }
          }
          mDeltas[c][u * q + l] = Arrays.copyOf(delta, choices);
        }
      }
      place *= q;
    }
    mCurrent = new Counts(size);
    mScratch = new Counts(size);
    mCurrent.mLow[0] = 1;
  }

  static OrthogonalPrefixTransfer create(final int width, final int modulus, final int left, final int above) {
    int size = modulus;
    for (int i = 0; i < width; ++i) {
      if (size > MAX_STATES / modulus) {
        return null;
      }
      size *= modulus;
    }
    return new OrthogonalPrefixTransfer(width, modulus, left, above, size);
  }

  private void swap() {
    final Counts previous = mCurrent;
    mCurrent = mScratch;
    mScratch = previous;
  }

  Z next() {
    for (int c = 0; c < mPlace.length; ++c) {
      mScratch.clear();
      final int place = mPlace[c];
      final int block = place * mQ;
      for (int k = 0; k < mSize; k += block) {
        for (int u = 0; u < mQ; ++u) {
          final int start = k + u * place;
          for (int i = start; i < start + place; i += mQ) {
            for (int l = 0; l < mQ; ++l) {
              final int s = i + l;
              final long low = mCurrent.mLow[s];
              final long high = mCurrent.high(s);
              final Z big = mCurrent.large(s);
              if (low != 0 || high != 0 || big != null) {
                for (final int delta : mDeltas[c][u * mQ + l]) {
                  mScratch.add(s + delta, low, high, big);
                }
              }
            }
          }
        }
      }
      swap();
    }
    mScratch.clear();
    final Counts total = new Counts(1);
    for (int i = 0; i < mSize; i += mQ) {
      for (int j = 0; j < mQ; ++j) {
        mScratch.add(i, mCurrent.mLow[i + j], mCurrent.high(i + j), mCurrent.large(i + j));
      }
      total.add(0, mScratch.mLow[i], mScratch.high(i), mScratch.large(i));
    }
    swap();
    return total.value(0);
  }
}

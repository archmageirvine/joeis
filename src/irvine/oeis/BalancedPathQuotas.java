package irvine.oeis;

import irvine.math.z.Z;

/**
 * Path-histogram products for one-direction balanced strip counts.
 * @author Gregory Morse
 */
final class BalancedPathQuotas {
  private final int mK;
  private final int mCapacity;
  private final int mLength;
  private final long mUnit;
  private final long mGuard;
  private final long mLimit;
  private final PackedStripLayer mPath;
  private PackedStripLayer mLow;
  private PackedStripLayer mHigh;
  private int mPower;

  BalancedPathQuotas(final int[] forward, final int capacity, final int length, final int bits, final boolean diagonal) {
    mK = forward.length;
    mCapacity = capacity;
    mLength = length;
    mUnit = ((1L << (mK * bits)) - 1) / ((1L << bits) - 1);
    mGuard = mUnit << (bits - 1);
    mLimit = mGuard + mUnit * capacity;
    PackedStripLayer base = new PackedStripLayer();
    base.add(mGuard, Z.ONE);
    PackedStripLayer[] tails = new PackedStripLayer[mK];
    for (int c = 0; c < mK; ++c) {
      tails[c] = new PackedStripLayer();
      tails[c].add(mGuard + (1L << (c * bits)), Z.ONE);
    }
    for (int d = 1; d <= length; ++d) {
      if (d == length || diagonal) {
        final PackedStripLayer profile = new PackedStripLayer();
        for (final PackedStripLayer row : tails) {
          for (int j = 0; j < row.capacity(); ++j) {
            if (row.key(j) != 0) {
              profile.add(row.key(j), row.value(j));
            }
          }
        }
        if (d == length) {
          mPath = profile;
          mLow = base;
          mHigh = base;
          return;
        }
        final PackedStripLayer next = new PackedStripLayer();
        product(base, profile, next);
        base = next;
      }
      final PackedStripLayer[] advanced = new PackedStripLayer[mK];
      for (int c = 0; c < mK; ++c) {
        advanced[c] = new PackedStripLayer();
      }
      for (int c = 0; c < mK; ++c) {
        final PackedStripLayer from = tails[c];
        for (int j = 0; j < from.capacity(); ++j) {
          if (from.key(j) != 0) {
            int choices = forward[c];
            while (choices != 0) {
              final int next = Integer.numberOfTrailingZeros(choices);
              final long packed = from.key(j) + (1L << (next * bits));
              if (((mLimit + mGuard - packed) & mGuard) == mGuard) {
                advanced[next].add(packed, from.value(j));
              }
              choices &= choices - 1;
            }
          }
        }
      }
      tails = advanced;
    }
    throw new IllegalArgumentException("Positive path length required");
  }

  private void product(final PackedStripLayer a, final PackedStripLayer b, final PackedStripLayer to) {
    for (int i = 0; i < a.capacity(); ++i) {
      if (a.key(i) != 0) {
        for (int j = 0; j < b.capacity(); ++j) {
          if (b.key(j) != 0) {
            final long packed = a.key(i) + b.key(j) - mGuard;
            if (((mLimit + mGuard - packed) & mGuard) == mGuard) {
              to.add(packed, a.value(i).multiply(b.value(j)));
            }
          }
        }
      }
    }
  }

  Z count(final int n, final int copies) {
    final int power = (copies + 1) / 2;
    while (mPower < power) {
      final PackedStripLayer next = mLow == mHigh ? new PackedStripLayer() : mLow;
      next.clear();
      product(mHigh, mPath, next);
      mLow = mHigh;
      mHigh = next;
      ++mPower;
    }
    final PackedStripLayer a = (copies & 1) == 1 ? mLow : mHigh;
    final long target = mUnit * n + 2 * mGuard;
    Z total = Z.ZERO;
    for (int i = 0; i < a.capacity(); ++i) {
      if (a.key(i) != 0) {
        final long complement = target - a.key(i);
        if ((complement & mGuard) == mGuard) {
          final Z other = mHigh.get(complement);
          if (other != null) {
            total = total.add(a.value(i).multiply(other));
          }
        }
      }
    }
    return total.divide(mK);
  }

  boolean canUse(final int n, final int length, final int copies) {
    return mCapacity >= n && mLength == length && mPower <= (copies + 1) / 2;
  }
}

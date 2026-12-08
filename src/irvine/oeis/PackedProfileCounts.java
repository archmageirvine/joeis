package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/** Sparse counts of packed profiles, with exact promotion past a signed long. */
final class PackedProfileCounts {
  private long[] mKeys = new long[16];
  private long[] mCounts = new long[mKeys.length];
  private final Map<Long, Z> mLarge = new HashMap<>();
  private int mSize;

  private static int slot(final long key, final long[] keys, final long[] counts) {
    long h = key ^ (key >>> 33);
    h *= 0xff51afd7ed558ccdL;
    h ^= h >>> 33;
    h *= 0xc4ceb9fe1a85ec53L;
    final int mask = keys.length - 1;
    int p = (int) (h ^ (h >>> 33)) & mask;
    while (counts[p] != 0 && keys[p] != key) {
      p = (p + 1) & mask;
    }
    return p;
  }

  private void grow() {
    final long[] keys = new long[Math.multiplyExact(2, mKeys.length)];
    final long[] counts = new long[keys.length];
    for (int k = 0; k < mKeys.length; ++k) {
      if (mCounts[k] != 0) {
        final int p = slot(mKeys[k], keys, counts);
        keys[p] = mKeys[k];
        counts[p] = mCounts[k];
      }
    }
    mKeys = keys;
    mCounts = counts;
  }

  void add(final long key, final long count, final Z large) {
    final int p = slot(key, mKeys, mCounts);
    final long old = mCounts[p];
    if (old == 0) {
      mKeys[p] = key;
      ++mSize;
    }
    if (count > 0 && old >= 0 && old <= Long.MAX_VALUE - count) {
      mCounts[p] = old + count;
    } else {
      final Z lhs = old < 0 ? mLarge.get(key) : Z.valueOf(old);
      mLarge.put(key, lhs.add(count < 0 ? large : Z.valueOf(count)));
      mCounts[p] = -1;
    }
    if (mSize >= mKeys.length - mKeys.length / 3) {
      grow();
    }
  }

  int capacity() {
    return mKeys.length;
  }

  long key(final int slot) {
    return mKeys[slot];
  }

  long count(final int slot) {
    return mCounts[slot];
  }

  Z large(final long key) {
    return mLarge.get(key);
  }

  Z get(final long key) {
    final long small = mCounts[slot(key, mKeys, mCounts)];
    return small < 0 ? large(key) : Z.valueOf(small);
  }
}

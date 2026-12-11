package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Positive packed histogram keys and exact counts for strip transfers.
 * @author Gregory Morse
 */
final class PackedStripLayer {
  private long[] mKeys = new long[16];
  private Z[] mValues = new Z[16];
  private int mSize;

  private int slot(final long key) {
    final long mixed = (key ^ (key >>> 33)) * 0xff51afd7ed558ccdL;
    final int mask = mKeys.length - 1;
    int p = (int) (mixed ^ (mixed >>> 33)) & mask;
    while (mKeys[p] != 0 && mKeys[p] != key) {
      p = (p + 1) & mask;
    }
    return p;
  }

  void add(final long key, final Z count) {
    int p = slot(key);
    if (mKeys[p] != 0) {
      mValues[p] = mValues[p].add(count);
      return;
    }
    if (mSize >= mKeys.length - mKeys.length / 3) {
      final long[] oldKeys = mKeys;
      final Z[] oldValues = mValues;
      mKeys = new long[Math.multiplyExact(oldKeys.length, 2)];
      mValues = new Z[mKeys.length];
      for (int i = 0; i < oldKeys.length; ++i) {
        if (oldKeys[i] != 0) {
          final int q = slot(oldKeys[i]);
          mKeys[q] = oldKeys[i];
          mValues[q] = oldValues[i];
        }
      }
      p = slot(key);
    }
    mKeys[p] = key;
    mValues[p] = count;
    ++mSize;
  }

  void clear() {
    if (mSize != 0) {
      Arrays.fill(mKeys, 0);
      Arrays.fill(mValues, null);
      mSize = 0;
    }
  }

  Z get(final long key) {
    return mValues[slot(key)];
  }

  int capacity() {
    return mKeys.length;
  }

  long key(final int index) {
    return mKeys[index];
  }

  Z value(final int index) {
    return mValues[index];
  }
}

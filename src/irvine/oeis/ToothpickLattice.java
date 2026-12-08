package irvine.oeis;

import java.util.Arrays;
import java.util.BitSet;

/**
 * Sparse rows of occupied lattice points.
 * @author Gregory Morse
 */
final class ToothpickLattice {

  private BitSet[] mRows = new BitSet[16];

  static long point(final int x, final int y) {
    return ((long) x << 32) | (y & 0xFFFFFFFFL);
  }

  static int x(final long point) {
    return (int) (point >> 32);
  }

  static int y(final long point) {
    return (int) point;
  }

  private static int index(final int k) {
    return k < 0 ? Math.toIntExact(-2L * k - 1) : Math.multiplyExact(2, k);
  }

  boolean contains(final int x, final int y) {
    final int i = index(x);
    return i < mRows.length && mRows[i] != null && mRows[i].get(index(y));
  }

  boolean add(final int x, final int y) {
    final int i = index(x);
    if (i >= mRows.length) {
      mRows = Arrays.copyOf(mRows, Math.max(i + 1, 2 * mRows.length));
    }
    if (mRows[i] == null) {
      mRows[i] = new BitSet();
    }
    final BitSet row = mRows[i];
    final int j = index(y);
    if (row.get(j)) {
      return false;
    }
    row.set(j);
    return true;
  }

  void remove(final int x, final int y) {
    mRows[index(x)].clear(index(y));
  }
}

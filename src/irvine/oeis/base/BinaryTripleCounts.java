package irvine.oeis.base;

import irvine.math.z.Z;

/**
 * Count overlapping 101 and 010 in binary words, retaining the two final bits.
 * @author Gregory Morse
 */
public final class BinaryTripleCounts {

  private final int mRatio;
  private int mN = 2;
  private Z[][][] mCounts = {{{Z.ONE}}, {{Z.ONE}}, {{Z.ONE}}, {{Z.ONE}}};

  /**
   * Construct the counter.
   * @param ratio track the count of 101 minus this multiple of the count of 010,
   * or use -1 to track the two counts separately
   */
  public BinaryTripleCounts(final int ratio) {
    mRatio = ratio;
  }

  private void advance() {
    // For a fixed ratio, shift the difference by ratio * (n - 2).
    final int shift = Math.max(0, mRatio);
    final Z[][][] next = new Z[4][mRatio < 0 ? mN : 1][mCounts[0][0].length + 1 + shift];
    for (int suffix = 0; suffix < 4; ++suffix) {
      for (int bit = 0; bit < 2; ++bit) {
        final int triple = 2 * suffix + bit;
        final int dx = triple == 2 ? 0 : shift + (triple == 5 ? 1 : 0);
        final int dy = triple == 2 && mRatio < 0 ? 1 : 0;
        for (int y = 0; y < mCounts[suffix].length; ++y) {
          final Z[] source = mCounts[suffix][y];
          final Z[] target = next[triple & 3][y + dy];
          for (int x = 0; x < source.length; ++x) {
            if (source[x] != null) {
              target[x + dx] = target[x + dx] == null ? source[x] : target[x + dx].add(source[x]);
            }
          }
        }
      }
    }
    mCounts = next;
    ++mN;
  }

  /**
   * Count words, in nondecreasing order of length.
   * @param n length
   * @param k desired difference, or desired ratio if tracking both counts
   * @return count
   */
  public Z count(final int n, final int k) {
    if (n < 2) {
      return mRatio < 0 || k == 0 ? Z.ONE.shiftLeft(n) : Z.ZERO;
    }
    if (n < mN) {
      throw new IllegalArgumentException();
    }
    while (mN < n) {
      advance();
    }
    Z sum = Z.ZERO;
    for (final Z[][] table : mCounts) {
      for (int y = 0; y < table.length; ++y) {
        final int x = mRatio < 0 ? k * y : k + mRatio * (n - 2);
        if (x >= 0 && x < table[y].length && table[y][x] != null) {
          sum = sum.add(table[y][x]);
        }
      }
    }
    return sum;
  }
}

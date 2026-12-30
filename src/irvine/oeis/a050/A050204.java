package irvine.oeis.a050;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.UniformMarginMatrix;

/**
 * A050204 a(n) is the number of n X n matrices of 0's, 1's and -1's in which the entries in each row or column sum to 1.
 * @author Gregory Morse
 */
public class A050204 extends UniformMarginMatrix {

  private int mN;
  private final Map<Long, Z> mCache = new HashMap<>();
  private long[] mKeys;
  private Z[] mPartial;
  private final long[][] mBinomial = new long[16][16];

  /** Construct the sequence. */
  public A050204() {
    // The full-width counter takes over once a bucket can exceed 15 columns.
    super(1, 2, n -> n + 15, n -> n + 15, n -> n + 14, n -> n + 14);
    for (int i = 0; i < mBinomial.length; ++i) {
      for (int j = 0; j <= i; ++j) {
        mBinomial[i][j] = Binomial.binomial(i, j).longValueExact();
      }
    }
  }

  // Pack the histogram of positive column sums in four-bit fields.
  private long unit(final int j) {
    return j <= 0 ? 0 : 1L << (4 * (j - 1));
  }

  private Z count(final int rows, final long key) {
    if (rows <= 1) {
      return Z.ONE;
    }
    // Mix the sparse nibble fields before Long.hashCode folds the halves.
    final long hash = key * 0x9E3779B97F4A7C15L;
    final Z cached = mCache.get(hash);
    if (cached != null) {
      return cached;
    }
    // The total number of nonzero columns fits in one nibble.
    final int columns = (int) ((key * 0x1111111111111111L) >>> 60);
    final Z result = choose(rows, key, 1, mN - 1, 0, columns);
    mCache.put(hash, result);
    return result;
  }

  private Z choose(final int rows, long old, int j, final int need, final long next, final int columns) {
    if (need == 0) {
      return (old >>> (4 * Math.max(0, 2 * rows - 1 - j))) == 0 ? count(rows - 1, next + (old << (4 * (j - 1)))) : Z.ZERO;
    }
    while ((old & 15) == 0) {
      ++j;
      old >>>= 4;
    }
    // Once the lower buckets have been assigned, only the partially
    // updated histogram and the untouched upper buckets matter.
    // For fixed rows the sum of those margins determines need.
    // Reserve the high byte for (rows, j); positive sums fit in 14 buckets.
    final boolean middle = j >= 3 && j < 2 * rows - 1;
    final long key = middle ? (old << (4 * (j - 1))) | next | ((long) rows << 60) | ((long) j << 56) : 0;
    final int slot = (int) (key * 0x9E3779B97F4A7C15L >>> 32) & (mKeys.length - 1);
    if (middle && mKeys[slot] == key) {
      return mPartial[slot];
    }
    final int size = (int) (old & 15);
    final int min = j - 2 * (rows - 1);
    final int low = need - 2 * (columns - size);
    Z sum = Z.ZERO;
    for (int twos = min >= 2 ? size : Math.max(0, low - size); twos <= (j == 1 ? 0 : Math.min(size, need / 2)); ++twos) {
      final int rest = size - twos;
      for (int ones = min >= 1 ? rest : Math.max(0, low - 2 * twos); ones <= Math.min(rest, need - 2 * twos); ++ones) {
        final long dest = next + unit(j - 2) * twos + unit(j - 1) * ones + unit(j) * (rest - ones);
        final Z v = choose(rows, old >>> 4, j + 1, need - ones - 2 * twos, dest, columns - size);
        sum = sum.add(v.multiply(mBinomial[size][twos] * mBinomial[rest][ones]));
      }
    }
    if (middle) {
      mKeys[slot] = key;
      mPartial[slot] = sum;
    }
    return sum;
  }

  // Replace each entry x by 1 - x, giving the common margin n - 1.
  // Split the rows into two halves. Given the first half's column sums,
  // the other half must supply their complements.
  private Z split(final int j, final int left, final int need, final long top, final long bottom) {
    if (left == 0) {
      return need == 0 ? count(mN / 2, top).multiply(count((mN + 1) / 2, bottom)) : Z.ZERO;
    }
    if (j < 0 || need > j * left) {
      return Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int i = Math.max(0, need - left * (j - 1)); i <= left && i * j <= need; ++i) {
      sum = sum.add(split(j - 1, left - i, need - i * j, top + i * unit(j), bottom + i * unit(mN - 1 - j)).multiply(mBinomial[left][i]));
    }
    return sum;
  }

  @Override
  public Z next() {
    ++mN;
    mCache.clear();
    final int size = 1 << Math.min(19, 2 * mN - 2);
    mPartial = new Z[size];
    mKeys = new long[size];
    if (mN >= 16) {
      return super.next();
    }
    return split(mN - 1, mN, (mN / 2) * (mN - 1), 0, 0);
  }
}

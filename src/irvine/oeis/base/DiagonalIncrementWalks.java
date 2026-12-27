package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Nonnegative multidimensional walks with diagonal increases and single-coordinate decreases.
 * @author Gregory Morse
 */
public class DiagonalIncrementWalks extends Sequence0 {
  private static final long DIGIT_MASK = (1L << Z.BASE_BITS) - 1;

  private static final class Row {
    private final int mWidth;
    private final int[] mDigits;

    private Row(final int size, final int width) {
      mWidth = width;
      mDigits = new int[Math.multiplyExact(size, width)];
    }

    private Z value(final int start) {
      int len = mWidth;
      while (len > 0 && mDigits[start + len - 1] == 0) {
        --len;
      }
      return len == 0 ? Z.ZERO : new Z(Arrays.copyOfRange(mDigits, start, start + len), len);
    }
  }

  private final boolean mDiagonal;
  private int mDimensions;
  private int[] mProfile;
  private long[] mFactorial;
  private Z[] mFalling;
  private Row[] mLayer = {new Row(1, 1)};
  private int[][][] mPartitions;
  private int mCapacity = 0;
  private int mN = -1;
  private Row mTotal;
  private Z mLargeTotal;
  private int mIndex;

  /**
   * Choose the dimension of the walk.
   * @param dimensions positive coordinate count
   */
  public DiagonalIncrementWalks(final int dimensions) {
    this(dimensions, false);
  }

  /** Construct the diagonal with the dimension equal to the step count. */
  protected DiagonalIncrementWalks() {
    this(0, true);
  }

  private DiagonalIncrementWalks(final int dimensions, final boolean diagonal) {
    mDiagonal = diagonal;
    setDimension(dimensions);
    mLayer[0].mDigits[0] = 1;
  }

  private void setDimension(final int dimensions) {
    mDimensions = dimensions;
    mProfile = new int[dimensions];
    mFactorial = dimensions <= 20 ? new long[dimensions + 1] : null;
    if (mFactorial != null) {
      mFactorial[0] = 1;
      for (int k = 1; k <= dimensions; ++k) {
        mFactorial[k] = mFactorial[k - 1] * k;
      }
    }
  }

  private static int width(final Z bound) {
    return (bound.bitLength() + Z.BASE_BITS - 1) / Z.BASE_BITS;
  }

  private int rowWidth(final int increments, final int sum) {
    // Ignoring the boundary yields a multinomial. Balancing all decrement
    // counts maximizes that multinomial at fixed n and increment count.
    final int q = sum / mDimensions;
    final int r = sum % mDimensions;
    final Z denominator = Functions.FACTORIAL.z(increments).multiply(Functions.FACTORIAL.z(q).pow(mDimensions))
      .multiply(Z.valueOf(q + 1).pow(r));
    return width(Functions.FACTORIAL.z(mN).divide(denominator));
  }

  private static void add(final Row in, final int start, final int scale, final Row out, final int offset) {
    long carry = 0;
    // The destination may be narrower if its row has a smaller bound,
    // but no actual contribution can exceed that bound.
    final int limbs = Math.min(in.mWidth, out.mWidth - offset % out.mWidth);
    int i = 0;
    for (; i < limbs; ++i) {
      carry += (long) in.mDigits[start + i] * scale + out.mDigits[offset + i];
      out.mDigits[offset + i] = (int) (carry & DIGIT_MASK);
      carry >>>= Z.BASE_BITS;
    }
    for (; carry != 0; ++i) {
      carry += out.mDigits[offset + i];
      out.mDigits[offset + i] = (int) (carry & DIGIT_MASK);
      carry >>>= Z.BASE_BITS;
    }
  }

  private void prepareRanks() {
    final int oldDimensions = mPartitions == null ? 0 : mPartitions.length - 1;
    if (mN <= mCapacity && mDimensions <= oldDimensions) {
      return;
    }
    if (mN > mCapacity) {
      mCapacity = Math.max(16, Math.multiplyExact(mCapacity, 2));
    }
    final int dims = mDimensions <= oldDimensions ? oldDimensions
      : mDiagonal ? Math.max(mDimensions, Math.multiplyExact(oldDimensions, 2)) : mDimensions;
    final int max = mCapacity / 2;
    mPartitions = new int[dims + 1][max + 1][mCapacity + 1];
    for (final int[] column : mPartitions[0]) {
      column[0] = 1;
    }
    for (int k = 1; k <= dims; ++k) {
      mPartitions[k][0][0] = 1;
      for (int b = 1; b <= max; ++b) {
        final int[] p = mPartitions[k][b];
        final int[] without = mPartitions[k][b - 1];
        final int[] with = mPartitions[k - 1][b];
        System.arraycopy(without, 0, p, 0, b);
        for (int s = b; s <= mCapacity; ++s) {
          p[s] = (int) Math.min(Integer.MAX_VALUE, (long) without[s] + with[s - b]);
        }
      }
    }
  }

  private int rank(int sum) {
    int rank = 0;
    for (int j = 0; sum > 0; ++j) {
      final int v = mProfile[j];
      rank += mPartitions[mDimensions - j][v - 1][sum];
      sum -= v;
    }
    return rank;
  }

  private void totalAtProfile(final Row row, final int offset) {
    final boolean small = mFactorial != null;
    long orbit = small ? mFactorial[mDimensions] : 1;
    Z factorials = Z.ONE;
    int j = 0;
    while (j < mDimensions && mProfile[j] != 0) {
      int k = j + 1;
      while (k < mDimensions && mProfile[k] == mProfile[j]) {
        ++k;
      }
      if (small) {
        orbit /= mFactorial[k - j];
      } else if (k - j > 1) {
        factorials = factorials.multiply(Functions.FACTORIAL.z(k - j));
      }
      j = k;
    }
    if (small) {
      orbit /= mFactorial[mDimensions - j];
      int limb = 0;
      while (orbit != 0) {
        final int scale = (int) (orbit & DIGIT_MASK);
        if (scale != 0) {
          add(row, offset, scale, mTotal, limb);
        }
        ++limb;
        orbit >>>= Z.BASE_BITS;
      }
    } else {
      mLargeTotal = mLargeTotal.add(row.value(offset).multiply(mFalling[j].divide(factorials)));
    }
  }

  private void previous(final int increments, final int sum, final int scale, final Row row, final int offset) {
    if (increments >= 0 && increments < mLayer.length && mLayer[increments] != null) {
      final Row in = mLayer[increments];
      add(in, rank(sum) * in.mWidth, scale, row, offset);
    }
  }

  private void atProfile(final int increments, final int sum, final Row row, final int offset) {
    // The total step count fixes the sum of the decrement counters. Sort
    // these counters, and count paths to one labeled endpoint of the orbit.
    if (mProfile[0] < increments) {
      previous(increments - 1, sum, 1, row, offset);
    }
    int i = 0;
    while (i < mDimensions && mProfile[i] != 0) {
      final int v = mProfile[i];
      int j = i + 1;
      while (j < mDimensions && mProfile[j] == v) {
        ++j;
      }
      mProfile[j - 1] = v - 1;
      previous(increments, sum - 1, j - i, row, offset);
      mProfile[j - 1] = v;
      i = j;
    }
  }

  private void enumerate(final Row row, final int increments, final int sum, final int at, final int left, final int max) {
    final int k = mDimensions - at;
    if (left == 0 || k == 1) {
      if (left == 0) {
        Arrays.fill(mProfile, at, mDimensions, 0);
      } else {
        mProfile[at] = left;
      }
      final int offset = mIndex++ * row.mWidth;
      atProfile(increments, sum, row, offset);
      totalAtProfile(row, offset);
      return;
    }
    // Generate nonincreasing tuples in their compact partition-rank order.
    for (int v = left == 0 ? 0 : (left - 1) / k + 1; v <= Math.min(left, max); ++v) {
      mProfile[at] = v;
      enumerate(row, increments, sum, at + 1, left - v, v);
    }
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    if (mDiagonal) {
      // Before step n there are fewer than n decrements, so all of its
      // nonzero decrement counters fit in dimension n-1. Adding a zero
      // counter preserves all old ranks and all counts per labeled endpoint.
      setDimension(mN);
    }
    prepareRanks();
    final Row[] next = new Row[mN + 1];
    if (mFactorial == null) {
      mLargeTotal = Z.ZERO;
      mFalling = new Z[mDimensions + 1];
      mFalling[0] = Z.ONE;
      for (int j = 1; j <= mDimensions; ++j) {
        mFalling[j] = mFalling[j - 1].multiply(mDimensions - j + 1);
      }
    } else {
      mTotal = new Row(1, width(Z.valueOf(mDimensions + 1).pow(mN)));
    }
    for (int t = (mN - 1) / (mDimensions + 1) + 1; t <= mN; ++t) {
      final int sum = mN - t;
      final int max = Math.min(sum, t);
      final Row row = new Row(mPartitions[mDimensions][max][sum], rowWidth(t, sum));
      next[t] = row;
      mIndex = 0;
      enumerate(row, t, sum, 0, sum, max);
      // Only the two adjacent increment counts can contribute to one row.
      mLayer[t - 1] = null;
    }
    mLayer = next;
    return mFactorial == null ? mLargeTotal : mTotal.value(0);
  }
}

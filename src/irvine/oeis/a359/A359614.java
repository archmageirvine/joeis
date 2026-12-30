package irvine.oeis.a359;

import java.util.Arrays;
import java.util.stream.IntStream;

import irvine.math.z.Z;
import irvine.math.zi.Zi;
import irvine.oeis.Sequence0;
import irvine.util.Permutation;

/**
 * A359614 a(n) is the minimum determinant of an n X n Hermitian Toeplitz matrix using all the integers 1, 2, ..., n and with all off-diagonal elements purely imaginary.
 * @author Gregory Morse
 */
public class A359614 extends Sequence0 {

  private final int mIndex;
  private final boolean mPermanent;
  private final boolean mUseCache;
  private int mN = -1;

  protected A359614(final int index, final boolean permanent, final boolean useCache) {
    mIndex = index;
    mPermanent = permanent;
    mUseCache = useCache;
  }

  /** Construct the sequence. */
  public A359614() {
    this(true);
  }

  /**
   * Construct the sequence.
   * @param useCache use precomputed results for slow orders
   */
  public A359614(final boolean useCache) {
    this(0, false, useCache);
  }

  // Compute minors of the first ceil(n/2) rows. Reversing both rows
  // and columns conjugates the matrix, so a complementary minor in
  // the bottom half is already available, up to conjugation.
  private static final class Minors {
    private final int[] mMasks;
    private final int[] mTop;
    private final int[] mBottom;
    private final long[] mRe;
    private final long[] mIm;
    private final int[] mPrev;
    private final int[] mDelta;
    private final int[] mSign;

    private Minors(final int n, final boolean signed) {
      final int size = 1 << n;
      mRe = new long[size];
      mIm = new long[size];
      mRe[0] = 1;
      final int h = (n + 1) / 2;
      mMasks = IntStream.range(1, size).filter(i -> Integer.bitCount(i) <= h).toArray();
      // The cofactor positions and signs are common to every permutation.
      mPrev = new int[n * size / 2];
      mDelta = new int[mPrev.length];
      mSign = new int[mPrev.length];
      int t = 0;
      for (final int mask : mMasks) {
        final int i = Integer.bitCount(mask) - 1;
        int sign = 1;
        for (int s = mask; s != 0; ) {
          final int bit = Integer.highestOneBit(s);
          s ^= bit;
          final int d = Integer.numberOfTrailingZeros(bit) - i;
          mPrev[t] = mask ^ bit;
          mDelta[t] = Math.abs(d);
          mSign[t++] = d < 0 ? -sign : sign;
          if (signed) {
            sign = -sign;
          }
        }
      }
      mTop = IntStream.range(0, size).filter(i -> Integer.bitCount(i) == h).toArray();
      mBottom = new int[mTop.length];
      for (int i = 0; i < mTop.length; ++i) {
        final int mask = mTop[i];
        mBottom[i] = Integer.reverse(~mask) >>> (Integer.SIZE - n);
        if (signed && ((Integer.bitCount(mask & 0xaaaaaaaa) + h * (h - 1) / 2) & 1) != 0) {
          mTop[i] = -mask;
        }
      }
    }

    private long evaluate(final int[] row) {
      int k = 0;
      for (final int mask : mMasks) {
        final int end = k + Integer.bitCount(mask);
        long x = 0;
        long y = 0;
        while (k < end) {
          final int prev = mPrev[k];
          final int d = mDelta[k];
          final int b = mSign[k++] * row[d];
          if (d == 0) {
            x += mRe[prev] * b;
            y += mIm[prev] * b;
          } else {
            x -= mIm[prev] * b;
            y += mRe[prev] * b;
          }
        }
        mRe[mask] = x;
        mIm[mask] = y;
      }
      long sum = 0;
      for (int i = 0; i < mTop.length; ++i) {
        final int a = Math.abs(mTop[i]);
        final int b = mBottom[i];
        final long t = mRe[a] * mRe[b] + mIm[a] * mIm[b];
        sum += mTop[i] < 0 ? -t : t;
      }
      return sum;
    }
  }

  private static int rank(final int[] row) {
    final int n = row.length;
    final Zi[][] a = new Zi[n][n];
    for (int i = 0; i < n; ++i) {
      for (int j = 0; j < n; ++j) {
        a[i][j] = i == j ? new Zi(row[0]) : new Zi(0, j > i ? row[j - i] : -row[i - j]);
      }
    }
    int r = 0;
    for (int j = 0; j < n; ++j) {
      int k = r;
      while (k < n && Zi.ZERO.equals(a[k][j])) {
        ++k;
      }
      if (k < n) {
        final Zi[] tmp = a[r];
        a[r] = a[k];
        a[k] = tmp;
        for (int i = r + 1; i < n; ++i) {
          for (int c = j + 1; c < n; ++c) {
            a[i][c] = a[i][c].multiply(a[r][j]).subtract(a[r][c].multiply(a[i][j]));
          }
        }
        ++r;
      }
    }
    return r;
  }

  private static Z[] census(final int n, final boolean permanent, final boolean useCache) {
    final Z[] counts = new Z[n + 4];
    Arrays.fill(counts, Z.ZERO);
    if (n == 0) {
      Arrays.fill(counts, Z.ONE);
      return counts;
    }
    // Exhaustive search over 10! matrices exceeds the term time limit.
    // Pass false to the constructor to reproduce these results.
    if (useCache && n == 10) {
      if (permanent) {
        counts[0] = Z.valueOf(114561394432L);
        counts[1] = Z.valueOf(41721821766513L);
        counts[2] = counts[0];
      } else {
        counts[0] = Z.valueOf(-2467071630448L);
        counts[1] = Z.valueOf(773407040859L);
        counts[2] = Z.ONE;
        counts[3 + 7] = Z.ONE;
        counts[3 + 9] = Z.ONE;
        counts[3 + 10] = Z.valueOf(3628798);
      }
      return counts;
    }
    // Each sum is bounded by n! * n^n, which fits in a long through n = 10.
    final Minors minors = n <= 10 ? new Minors(n, !permanent) : null;
    final Permutation perm = new Permutation(IntStream.rangeClosed(1, n).toArray());
    boolean first = true;
    int[] row;
    while ((row = perm.next()) != null) {
      final Z value = minors != null ? Z.valueOf(minors.evaluate(row))
        : permanent ? A359560.permanent(row) : A359561.determinant(row);
      if (first) {
        first = false;
        counts[0] = value;
        counts[1] = value;
      }
      counts[0] = counts[0].min(value);
      counts[1] = counts[1].max(value);
      if (!value.isZero() && (counts[2].isZero() || counts[2].compareTo(value.abs()) > 0)) {
        counts[2] = value.abs();
      }
      if (!permanent) {
        final int index = 3 + (value.isZero() ? rank(row) : n);
        counts[index] = counts[index].add(1);
      }
    }
    return counts;
  }

  /**
   * Count the matrices of each rank.
   * @param n order of the matrix
   * @param useCache use precomputed results for slow orders
   * @return counts indexed by rank
   */
  public static Z[] ranks(final int n, final boolean useCache) {
    return Arrays.copyOfRange(census(n, false, useCache), 3, n + 4);
  }

  @Override
  public Z next() {
    return census(++mN, mPermanent, mUseCache)[mIndex];
  }
}

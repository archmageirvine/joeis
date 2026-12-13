package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts words whose next symbol is at least the sum of its preceding window modulo the alphabet size.
 * @author Gregory Morse
 */
public class ModularWindowArray extends UpperLeftTriangle {

  private static final int DENSE_LIMIT = 12000000;
  private static final int CACHE_LIMIT = 65536;
  private final int mWidth;
  private final Map<Integer, MemorySequence> mStreams = new HashMap<>();

  /**
   * Count words, with length indexing rows and alphabet size minus one indexing columns.
   * @param width number of previous symbols used, or zero to use every previous symbol
   */
  public ModularWindowArray(final int width) {
    super(1);
    mWidth = width;
    hasRAM(true);
  }

  private static boolean fits(final int alphabet, final int length) {
    long bound = 1;
    for (int j = 0; j < length; ++j) {
      if (bound > Long.MAX_VALUE / alphabet) {
        return false;
      }
      bound *= alphabet;
    }
    return true;
  }

  private static int denseSize(final int q, final int width) {
    int size = 1;
    for (int j = 0; j < width; ++j) {
      if (size > DENSE_LIMIT / q) {
        return 0;
      }
      size *= q;
    }
    return size;
  }

  private static MemorySequence stream(final int q, final int width) {
    if (width == 0) {
      return new Prefix(q);
    }
    final int size = denseSize(q, width);
    return size == 0 ? new Sparse(q, width) : new Dense(q, size);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (n == 0 || k == 0) {
      return Z.ONE;
    }
    final int q = k + 1;
    if (mWidth > 0) {
      final int size = denseSize(q, mWidth);
      // Avoid retaining a large table for each alphabet when a triangle
      // visits many columns. Point counts need only one live table.
      if (size == 0 || size > CACHE_LIMIT || n <= mWidth + 3 && q > 8) {
        return count(n, q, mWidth);
      }
    }
    return mStreams.computeIfAbsent(q, x -> stream(x, mWidth)).a(n - 1);
  }

  /**
   * Count words of a specified length over a specified alphabet.
   * @param length word length
   * @param q number of symbols
   * @param width number of preceding symbols used, or zero for the whole prefix
   * @return the number of admissible words
   */
  public static Z count(final int length, final int q, final int width) {
    if (length == 0 || q == 1) {
      return Z.ONE;
    }
    if (width == 0 || length <= width + 1) {
      return new Prefix(q).a(length - 1);
    }
    if (q <= 1024 && fits(q, length)) {
      if (length == width + 2) {
        return Z.valueOf(oneExpiry(q, width));
      }
      if (length == width + 3) {
        return Z.valueOf(twoExpiries(q, width));
      }
    }
    final int size = denseSize(q, width);
    if (size == 0) {
      return new Sparse(q, width).a(length - 1);
    }
    final Dense dense = new Dense(q, size);
    for (int j = 1; j < length; ++j) {
      dense.advance(false);
    }
    return dense.countNext();
  }

  private static long[] spread(final int q, final int start, final int steps) {
    long[] counts = new long[q + 1];
    long[] delta = new long[q + 1];
    counts[start] = 1;
    for (int j = 0; j < steps; ++j) {
      Arrays.fill(delta, 0);
      for (int s = 0; s < q; ++s) {
        final int first = 2 * s % q;
        final int last = first + q - s;
        final long value = counts[s];
        delta[first] += value;
        if (last > q) {
          delta[0] += value;
          delta[last - q] -= value;
        } else {
          delta[last] -= value;
        }
      }
      for (int r = 1; r < q; ++r) {
        delta[r] += delta[r - 1];
      }
      final long[] swap = counts;
      counts = delta;
      delta = swap;
    }
    return counts;
  }

  private static long oneExpiry(final int q, final int width) {
    long total = 0;
    for (int a = 0; a < q; ++a) {
      final long[] counts = spread(q, a, width);
      for (int r = 0; r < q; ++r) {
        total += counts[r] * (q - (r + q - a) % q);
      }
    }
    return total;
  }

  private static long twoExpiries(final int q, final int width) {
    // For offset d, suffix[y] sums the last-symbol choices over all x >= y.
    // A second cumulative sum answers an interval of thresholds in constant time.
    final long[][] sums = new long[q][q + 1];
    for (int d = 0; d < q; ++d) {
      final long[] prefix = sums[d];
      long suffix = 0;
      for (int y = q - 1; y >= 0; --y) {
        suffix += q - (d + y) % q;
        prefix[y + 1] = suffix;
      }
      for (int y = 1; y <= q; ++y) {
        prefix[y] += prefix[y - 1];
      }
    }
    long total = 0;
    for (int s = 0; s < q; ++s) {
      final long[] counts = spread(q, s, width - 1);
      for (int actual = s; actual <= 2 * q - 2; actual += q) {
        // The first two symbols are a <= b with a+b = actual.
        final int lo = Math.max(0, actual - q + 1);
        final int hi = actual / 2;
        final int len = hi - lo + 1;
        for (int r = 0; r < q; ++r) {
          // After a leaves, the penultimate symbol has threshold (r-a) mod q.
          // After b leaves, the last threshold is (r-s+x) mod q.
          final long[] prefix = sums[(r + q - s) % q];
          final int first = (r - hi + q) % q;
          final int last = first + len;
          final long choices = last <= q ? prefix[last] - prefix[first]
            : prefix[q] - prefix[first] + prefix[last - q];
          total += counts[r] * choices;
        }
      }
    }
    return total;
  }

  private static final class Prefix extends MemorySequence {
    private final int mQ;
    private Z[] mCounts;

    private Prefix(final int q) {
      mQ = q;
      mCounts = new Z[q];
      Arrays.fill(mCounts, Z.ZERO);
      mCounts[0] = Z.ONE;
    }

    @Override
    protected Z computeNext() {
      final Z[] delta = new Z[mQ + 1];
      Arrays.fill(delta, Z.ZERO);
      for (int s = 0; s < mQ; ++s) {
        final int first = (int) (2L * s % mQ);
        final long last = (long) first + mQ - s;
        final Z value = mCounts[s];
        delta[first] = delta[first].add(value);
        if (last > mQ) {
          delta[0] = delta[0].add(value);
          final int end = (int) (last - mQ);
          delta[end] = delta[end].subtract(value);
        } else {
          delta[(int) last] = delta[(int) last].subtract(value);
        }
      }
      Z total = Z.ZERO;
      Z sum = Z.ZERO;
      for (int r = 0; r < mQ; ++r) {
        sum = sum.add(delta[r]);
        mCounts[r] = sum;
        total = total.add(sum);
      }
      return total;
    }
  }

  private static final class Dense extends MemorySequence {
    private final int mQ;
    private final int mSize;
    private final int mTails;
    private final int[] mResidue;
    private int mSpan = 1;
    private long mBound = 1;
    private long[] mSmall;
    private long[] mSmallNext;
    private Z[] mLarge;
    private Z[] mLargeNext;

    private Dense(final int q, final int size) {
      mQ = q;
      mSize = size;
      mTails = size / q;
      mResidue = new int[mTails];
      for (int t = 1; t < mTails; ++t) {
        mResidue[t] = (mResidue[t / q] + t % q) % q;
      }
      mSmall = new long[size];
      mSmallNext = new long[size];
      mSmall[0] = 1;
    }

    private long advanceSmall(final boolean count) {
      long total = 0;
      for (int t = 0; t < Math.min(mSpan, mTails); ++t) {
        int src = t + (mQ - mResidue[t]) % mQ * mTails;
        long sum = 0;
        final int dest = t * mQ;
        // At fixed tail t, exactly one old digit becomes eligible as the
        // appended symbol increases. Scan the rotated old-digit order once.
        for (int x = 0; x < mQ; ++x) {
          if (src < mSpan) {
            sum += mSmall[src];
          }
          mSmallNext[dest + x] = sum;
          if (count) {
            total += sum;
          }
          src += mTails;
          if (src >= mSize) {
            src -= mSize;
          }
        }
      }
      final long[] swap = mSmall;
      mSmall = mSmallNext;
      mSmallNext = swap;
      return total;
    }

    private Z advanceLarge(final boolean count) {
      Z total = Z.ZERO;
      for (int t = 0; t < Math.min(mSpan, mTails); ++t) {
        int src = t + (mQ - mResidue[t]) % mQ * mTails;
        Z sum = Z.ZERO;
        final int dest = t * mQ;
        for (int x = 0; x < mQ; ++x) {
          if (src < mSpan && mLarge[src] != null) {
            sum = sum.add(mLarge[src]);
          }
          mLargeNext[dest + x] = sum.isZero() ? null : sum;
          if (count) {
            total = total.add(sum);
          }
          src += mTails;
          if (src >= mSize) {
            src -= mSize;
          }
        }
      }
      final Z[] swap = mLarge;
      mLarge = mLargeNext;
      mLargeNext = swap;
      return total;
    }

    private Z advance(final boolean count) {
      if (mSmall != null && mBound > Long.MAX_VALUE / mQ) {
        mSmallNext = null;
        mLarge = new Z[mSize];
        for (int j = 0; j < mSpan; ++j) {
          if (mSmall[j] != 0) {
            mLarge[j] = Z.valueOf(mSmall[j]);
          }
        }
        mSmall = null;
        mLargeNext = new Z[mSize];
      }
      final Z total;
      if (mSmall != null) {
        total = Z.valueOf(advanceSmall(count));
        mBound = count ? total.longValueExact() : mBound * mQ;
      } else {
        total = advanceLarge(count);
      }
      if (mSpan < mSize) {
        mSpan *= mQ;
      }
      return total;
    }

    private Z countNext() {
      if (mSmall == null || mBound > Long.MAX_VALUE / mQ) {
        return advance(true);
      }
      long total = 0;
      for (int start = 0, digit = 0; start < mSpan; start += mTails, ++digit) {
        for (int t = 0; t < Math.min(mSpan - start, mTails); ++t) {
          final int r = mResidue[t] + digit;
          total += mSmall[start + t] * (mQ - (r < mQ ? r : r - mQ));
        }
      }
      return Z.valueOf(total);
    }

    @Override
    protected Z computeNext() {
      return advance(true);
    }
  }

  private static final class Sparse extends MemorySequence {
    private final Z mQ;
    private final Z mTailModulus;
    private Map<Z, Z> mCounts = Map.of(Z.ZERO, Z.ONE);

    private Sparse(final int q, final int width) {
      mQ = Z.valueOf(q);
      mTailModulus = mQ.pow(width - 1);
    }

    @Override
    protected Z computeNext() {
      final Map<Z, Z> next = new HashMap<>();
      Z total = Z.ZERO;
      for (final Map.Entry<Z, Z> e : mCounts.entrySet()) {
        Z sum = Z.ZERO;
        for (Z digits = e.getKey(); !digits.isZero(); digits = digits.divide(mQ)) {
          sum = sum.add(digits.mod(mQ));
        }
        final Z tail = e.getKey().mod(mTailModulus).multiply(mQ);
        for (Z x = sum.mod(mQ); x.compareTo(mQ) < 0; x = x.add(1)) {
          next.merge(tail.add(x), e.getValue(), Z::add);
          total = total.add(e.getValue());
        }
      }
      mCounts = next;
      return total;
    }
  }
}

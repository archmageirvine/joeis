package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntToLongFunction;

import irvine.math.z.Z;

/**
 * Least integers with a specified number of divisors from a sparse increasing sequence.
 * @author Gregory Morse
 */
public class FigurateDivisorSieve extends Sequence1 {

  private static final int SIZE = 1 << 18;
  private final IntToLongFunction mDivisor;
  private final int mMinQuotient;
  private final boolean mRecords;
  private final byte[] mHits = new byte[SIZE];
  private final int[] mCounts = new int[SIZE];
  private final int[] mCandidates = new int[SIZE];
  private final Map<Integer, Long> mFirst = new HashMap<>();
  private static final int BLOCKS = 256;
  private static final int DENSE = 1024;
  private final int[][] mSparse = new int[BLOCKS][1024];
  private final int[] mLength = new int[BLOCKS];
  private long[] mNext = new long[1024];
  private long mStart = 0;
  private int mN = 0;
  private int mActive = 0;

  /**
   * Construct the sieve.
   * @param divisor increasing positive divisors indexed from 1
   * @param minQuotient smallest allowed cofactor
   * @param records return record positions instead of first occurrences
   */
  protected FigurateDivisorSieve(final IntToLongFunction divisor, final int minQuotient, final boolean records) {
    mDivisor = divisor;
    mMinQuotient = minQuotient;
    mRecords = records;
  }

  // Bucket the less frequent multiples for a group of consecutive blocks.
  private void prepare() {
    final long end = mStart + (long) BLOCKS * SIZE;
    while (mMinQuotient * mDivisor.applyAsLong(mActive + 1) < end) {
      if (++mActive == mNext.length) {
        mNext = Arrays.copyOf(mNext, 2 * mNext.length);
      }
      mNext[mActive] = mMinQuotient * mDivisor.applyAsLong(mActive);
    }
    Arrays.fill(mLength, 0);
    for (int i = DENSE + 1; i <= mActive; ++i) {
      long pos = mNext[i];
      if (pos < end) {
        final long step = mDivisor.applyAsLong(i);
        do {
          final int offset = (int) (pos - mStart);
          final int block = offset / SIZE;
          if (mLength[block] == mSparse[block].length) {
            mSparse[block] = Arrays.copyOf(mSparse[block], 2 * mLength[block]);
          }
          mSparse[block][mLength[block]++] = offset % SIZE;
          pos += step;
        } while (pos < end);
        mNext[i] = pos;
      }
    }
  }

  private int mark(final int k, final int needed, final int size) {
    final byte count = ++mHits[k];
    if (count == needed) {
      mCandidates[size] = k;
      mCounts[k] = 0;
      return size + 1;
    }
    if (count < 0) {
      // Saturate the byte counter and count the excess separately.
      mHits[k] = Byte.MAX_VALUE;
      ++mCounts[k];
    }
    return size;
  }

  private void sieve() {
    final int block = (int) (mStart / SIZE % BLOCKS);
    if (block == 0) {
      prepare();
    }
    final int skip = Math.min(DENSE, Math.max(0, mN - 6));
    final int needed = Math.min(6, mN);
    int size = 0;
    Arrays.fill(mHits, (byte) 0);
    for (int i = skip + 1; i <= Math.min(DENSE, mActive); ++i) {
      int k = (int) (mNext[i] - mStart);
      final int step = Math.toIntExact(mDivisor.applyAsLong(i));
      while (k < SIZE) {
        size = mark(k, needed, size);
        k += step;
      }
      mNext[i] = mStart + k;
    }
    for (int j = 0; j < mLength[block]; ++j) {
      size = mark(mSparse[block][j], needed, size);
    }
    for (int j = 0; j < size; ++j) {
      final int k = mCandidates[j];
      final long m = mStart + k;
      int count = mHits[k] + mCounts[k];
      for (int i = skip; i > 0 && count + i >= mN; --i) {
        final long d = mDivisor.applyAsLong(i);
        if (m >= mMinQuotient * d && m % d == 0) {
          ++count;
        }
      }
      if (count >= mN) {
        mFirst.merge(count, m, Math::min);
      }
    }
    mStart += SIZE;
  }

  @Override
  public Z next() {
    ++mN;
    if (mRecords) {
      mFirst.keySet().removeIf(k -> k < mN);
      while (mFirst.isEmpty()) {
        sieve();
      }
      long first = Long.MAX_VALUE;
      for (final Map.Entry<Integer, Long> entry : mFirst.entrySet()) {
        if (entry.getValue() < first) {
          first = entry.getValue();
          mN = entry.getKey();
        }
      }
      return Z.valueOf(first);
    }
    while (!mFirst.containsKey(mN)) {
      sieve();
    }
    return Z.valueOf(mFirst.get(mN));
  }
}

package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Palindromic integer partitions with restrictions on extremal parts.
 * @author Gregory Morse
 */
public class PalindromicPartitionCounts extends AbstractSequence {

  private final boolean mLargest;
  private final int mLow;
  private final int mHigh;
  private final boolean mRatio;
  private int mN;
  private Z[] mCounts = new Z[0];

  /**
   * Count partitions with a bounded positive multiplicity of one extremal part.
   * @param offset sequence offset
   * @param largest whether to constrain the greatest part
   * @param low least allowed multiplicity
   * @param high greatest allowed multiplicity
   */
  protected PalindromicPartitionCounts(final int offset, final boolean largest, final int low, final int high) {
    super(offset);
    mN = offset - 1;
    mLargest = largest;
    mLow = low;
    mHigh = high;
    mRatio = false;
  }

  /**
   * Count partitions with a fixed ratio of endpoint multiplicities.
   * @param offset sequence offset
   * @param low multiplicity of the least part per unit
   * @param high multiplicity of the greatest part per unit
   */
  protected PalindromicPartitionCounts(final int offset, final int low, final int high) {
    super(offset);
    mN = offset - 1;
    mLargest = false;
    mLow = low;
    mHigh = high;
    mRatio = true;
  }

  private static Z[] zeroes(final int size) {
    final Z[] counts = new Z[size];
    Arrays.fill(counts, Z.ZERO);
    return counts;
  }

  private static void addPart(final Z[] even, final Z[] odd, final int part) {
    // At most one part size can have odd multiplicity. First add the
    // optional center, then multiply both arrays by the paired-part factor.
    for (int n = part; n < even.length; ++n) {
      odd[n] = odd[n].add(even[n - part]);
    }
    for (int n = 2 * part; n < even.length; ++n) {
      even[n] = even[n].add(even[n - 2 * part]);
      odd[n] = odd[n].add(odd[n - 2 * part]);
    }
  }

  /**
   * Count palindromic partitions with greatest part at most k.
   * @param n integer being partitioned
   * @param k greatest allowed part
   * @return count including the empty partition at n=0
   */
  public static Z atMost(final int n, final int k) {
    final Z[] even = zeroes(n + 1);
    final Z[] odd = zeroes(n + 1);
    even[0] = Z.ONE;
    for (int p = 1; p <= Math.min(k, n); ++p) {
      addPart(even, odd, p);
    }
    return even[n].add(odd[n]);
  }

  /**
   * Count palindromic partitions with greatest part exactly k.
   * @param n integer being partitioned
   * @param k greatest part
   * @return count
   */
  public static Z exact(final int n, final int k) {
    return atMost(n, k).subtract(atMost(n, k - 1));
  }

  private void accumulate(final Z[] even, final Z[] odd, final int shift, final boolean centerUsed) {
    for (int n = shift; n < mCounts.length; ++n) {
      mCounts[n] = mCounts[n].add(even[n - shift]);
      if (!centerUsed) {
        mCounts[n] = mCounts[n].add(odd[n - shift]);
      }
    }
  }

  private void oneEndpoint(final Z[] even, final Z[] odd, final int size) {
    even[0] = Z.ONE;
    for (int j = 1; j < size; ++j) {
      final int p = mLargest ? j : size - j;
      for (int k = mLow; k <= mHigh && k <= (size - 1) / p; ++k) {
        accumulate(even, odd, p * k, (k & 1) != 0);
      }
      addPart(even, odd, p);
    }
  }

  private void twoEndpoints(final Z[] even, final Z[] odd, final int size) {
    for (int small = 1; small < size; ++small) {
      if (mLow == mHigh) {
        for (int n = small; n < size; n += small) {
          mCounts[n] = mCounts[n].add(1);
        }
      }
      Arrays.fill(even, Z.ZERO);
      Arrays.fill(odd, Z.ZERO);
      even[0] = Z.ONE;
      for (int large = small + 1; mLow * small + mHigh * large < size; ++large) {
        final int step = mLow * small + mHigh * large;
        for (int k = 1; k <= (size - 1) / step; ++k) {
          final int parity = ((mLow * k) & 1) + ((mHigh * k) & 1);
          if (parity < 2) {
            accumulate(even, odd, step * k, parity == 1);
          }
        }
        addPart(even, odd, large);
      }
    }
  }

  private void extend() {
    final int size = Math.max(16, Math.multiplyExact(mCounts.length, 2));
    mCounts = zeroes(size);
    final Z[] even = zeroes(size);
    final Z[] odd = zeroes(size);
    if (mRatio) {
      twoEndpoints(even, odd, size);
    } else {
      oneEndpoint(even, odd, size);
    }
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      extend();
    }
    return mCounts[mN];
  }
}

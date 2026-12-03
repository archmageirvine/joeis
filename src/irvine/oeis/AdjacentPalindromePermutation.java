package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;

/**
 * Greedy permutation in which adjacent terms' digits can form a proper palindrome.
 * @author Gregory Morse
 */
public class AdjacentPalindromePermutation extends Sequence0 {
  private final int mBase;
  private final boolean mEncoded;
  private final Set<Long> mUsed = new HashSet<>();
  private long mLeastUnused = 1;
  private DigitSignature mPrevious;

  /**
   * Construct the sequence.
   * @param base digit base
   * @param encoded true to write the output in base, using decimal digits
   */
  protected AdjacentPalindromePermutation(final int base, final boolean encoded) {
    mBase = base;
    mEncoded = encoded;
  }

  private static final class DigitSignature {
    private int mOdd = 0;
    private int mSeen = 0;
    private boolean mPair = false;

    private DigitSignature(final long n, final int base) {
      long value = n;
      do {
        final int bit = 1 << (value % base);
        mOdd ^= bit;
        mPair |= (mSeen & bit & ~1) != 0;
        mSeen |= bit;
        value /= base;
      } while (value != 0);
    }

    private boolean compatible(final DigitSignature other) {
      // Besides the parity test, a nonzero pair is needed for the two ends.
      return Integer.bitCount(mOdd ^ other.mOdd) <= 1
        && (mPair || other.mPair || (mSeen & other.mSeen & ~1) != 0);
    }
  }

  @Override
  public Z next() {
    if (mPrevious == null) {
      mPrevious = new DigitSignature(0, mBase);
      return Z.ZERO;
    }
    for (long k = mLeastUnused; ; ++k) {
      if (!mUsed.contains(k)) {
        final DigitSignature signature = new DigitSignature(k, mBase);
        if (mPrevious.compatible(signature)) {
          mPrevious = signature;
          mUsed.add(k);
          while (mUsed.remove(mLeastUnused)) {
            ++mLeastUnused;
          }
          return mEncoded ? new Z(Long.toString(k, mBase)) : Z.valueOf(k);
        }
      }
    }
  }
}

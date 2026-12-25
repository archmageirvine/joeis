package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Statistics of successive quotients by the Zeckendorf weight.
 * @author Gregory Morse
 */
public class ZeckendorfQuotient extends Sequence1 {

  private static final int CACHE_BOUND = 1 << 22;
  private final int mDepth;
  private Z mN = Z.ZERO;
  private byte[] mWeights = {0, 1};
  private int mCached = 1;
  private int mLow = 1;
  private int mHigh = 2;

  /**
   * Choose the statistic.
   * @param depth zero to count iterations, positive to select that many integral quotients
   */
  protected ZeckendorfQuotient(final int depth) {
    mDepth = depth;
  }

  /**
   * Count Fibonacci summands in the standard representation.
   * @param n nonnegative input
   * @return Zeckendorf weight
   */
  public static Z weightOf(final Z n) {
    return ZeckendorfWeightSequence.weight(n);
  }

  private int weight(final Z value) {
    if (value.bitLength() > 22) {
      return weightOf(value).intValueExact();
    }
    final int n = value.intValueExact();
    if (n >= mWeights.length) {
      mWeights = Arrays.copyOf(mWeights, Math.min(CACHE_BOUND, Math.max(n + 1, 2 * mWeights.length)));
    }
    while (mCached < n) {
      if (++mCached == mHigh) {
        final int next = mLow + mHigh;
        mLow = mHigh;
        mHigh = next;
      }
      mWeights[mCached] = (byte) (1 + mWeights[mCached - mLow]);
    }
    return mWeights[n];
  }

  private boolean survives(Z n) {
    for (int j = 0; j < mDepth; ++j) {
      final int w = weight(n);
      if (w == 1) {
        return true;
      }
      if (n.mod(w) != 0) {
        return false;
      }
      n = n.divide(w);
    }
    return true;
  }

  @Override
  public Z next() {
    if (mDepth == 0) {
      mN = mN.add(1);
      Z n = mN;
      long steps = 0;
      int w;
      while ((w = weight(n)) > 1) {
        ++steps;
        if (n.mod(w) != 0) {
          break;
        }
        n = n.divide(w);
      }
      return Z.valueOf(steps);
    }
    do {
      mN = mN.add(1);
    } while (!survives(mN));
    return mN;
  }
}

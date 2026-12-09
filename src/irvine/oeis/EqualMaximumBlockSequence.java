package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Counts strips in which all 2 by 2 blocks have the same maximum.
 * @author Gregory Morse
 */
class EqualMaximumBlockSequence extends Sequence1 {

  private final Strip[] mStrips;

  /**
   * Constructs the sequence, starting with a strip of height two.
   * @param width strip width
   * @param alphabet number of nonnegative values
   */
  EqualMaximumBlockSequence(final int width, final int alphabet) {
    if (width < 2 || alphabet < 1) {
      throw new IllegalArgumentException();
    }
    mStrips = new Strip[alphabet - 1];
    for (int s = 1; s < alphabet; ++s) {
      mStrips[s - 1] = new Strip(width, s);
    }
  }

  private static final class Strip {
    private final Z[] mWeights;
    private final int mMask;
    private final Z[] mZeta;
    private Z[] mCount;

    private Strip(final int width, final int maximum) {
      final int rows = Z.TWO.pow(width).intValueExact();
      mWeights = new Z[rows / 2];
      mMask = mWeights.length - 1;
      mZeta = new Z[mWeights.length];
      Arrays.fill(mWeights, Z.ZERO);
      final Z[] powers = new Z[width + 1];
      for (int k = 0; k <= width; ++k) {
        powers[k] = Z.valueOf(maximum).pow(k);
      }
      for (int lower = 0; lower < rows; ++lower) {
        // A 1 marks a cell strictly below the prescribed maximum.
        // The profile records the adjacent pairs of such cells.
        final int profile = lower & (lower >>> 1);
        mWeights[profile] = mWeights[profile].add(powers[Integer.bitCount(lower)]);
      }
      mCount = mWeights;
    }

    private Z next() {
      System.arraycopy(mCount, 0, mZeta, 0, mCount.length);
      // Profiles of consecutive rows must be disjoint, or some block
      // consists entirely of entries strictly below the maximum.
      for (int bit = 1; bit < mZeta.length; bit <<= 1) {
        for (int start = 0; start < mZeta.length; start += 2 * bit) {
          for (int j = start; j < start + bit; ++j) {
            mZeta[j + bit] = mZeta[j + bit].add(mZeta[j]);
          }
        }
      }
      if (mCount == mWeights) {
        mCount = new Z[mWeights.length];
      }
      Z total = Z.ZERO;
      for (int p = 0; p < mCount.length; ++p) {
        mCount[p] = mWeights[p].multiply(mZeta[mMask ^ p]);
        total = total.add(mCount[p]);
      }
      return total;
    }
  }

  @Override
  public Z next() {
    Z total = Z.ONE; // The strip with common maximum zero.
    for (final Strip strip : mStrips) {
      total = total.add(strip.next());
    }
    return total;
  }
}

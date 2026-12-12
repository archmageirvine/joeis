package irvine.oeis;

import java.util.Arrays;
import java.util.BitSet;

import irvine.math.z.Z;

/**
 * Sprague-Grundy values of single heaps in a finite octal game.
 * @author Gregory Morse
 */
public class OctalGameSequence extends Sequence1 {

  private final int[] mRules;
  private final BitSet mOptions = new BitSet();
  private int[] mGrundy = new int[16];
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param code octal game code, including the digit for removal of zero counters
   */
  protected OctalGameSequence(final String code) {
    if (!code.matches("[04]\\.[0-7]+")) {
      throw new IllegalArgumentException("Invalid octal game code: " + code);
    }
    mRules = code.replace(".", "").chars().map(c -> c - '0').toArray();
  }

  @Override
  public Z next() {
    if (++mN == mGrundy.length) {
      mGrundy = Arrays.copyOf(mGrundy, 2 * mGrundy.length);
    }
    mOptions.clear();
    for (int k = 0; k < mRules.length && k <= mN; ++k) {
      final int left = mN - k;
      final int rule = mRules[k];
      if (left == 0 && (rule & 1) != 0) {
        mOptions.set(0);
      }
      if (left > 0 && (rule & 2) != 0) {
        mOptions.set(mGrundy[left]);
      }
      if ((rule & 4) != 0) {
        // The two parts are nonempty; interchanging them gives the same nim-sum.
        for (int j = 1; j <= left / 2; ++j) {
          mOptions.set(mGrundy[j] ^ mGrundy[left - j]);
        }
      }
    }
    mGrundy[mN] = mOptions.nextClearBit(0);
    return Z.valueOf(mGrundy[mN]);
  }
}

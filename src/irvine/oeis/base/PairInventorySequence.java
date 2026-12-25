package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Decimal look-and-say by the inventory of overlapping two-digit windows.
 * @author Gregory Morse
 */
public class PairInventorySequence extends Sequence0 {
  private String mTerm;

  /**
   * Set the two-digit starting value.
   * @param seed initial term
   */
  protected PairInventorySequence(final int seed) {
    mTerm = String.valueOf(seed);
  }

  @Override
  public Z next() {
    final Z result = new Z(mTerm);
    final int[] freq = new int[100];
    for (int k = 1; k < mTerm.length(); ++k) {
      ++freq[10 * (mTerm.charAt(k - 1) - '0') + mTerm.charAt(k) - '0'];
    }
    final StringBuilder next = new StringBuilder();
    for (int k = 0; k < freq.length; ++k) {
      if (freq[k] != 0) {
        next.append(freq[k]).append(k / 10).append(k % 10);
      }
    }
    mTerm = next.toString();
    return result;
  }
}

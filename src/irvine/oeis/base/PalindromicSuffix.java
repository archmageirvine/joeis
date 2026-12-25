package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.string.StringUtils;

/**
 * The smallest palindrome with a prescribed suffix in a fixed radix.
 * @author Gregory Morse
 */
public class PalindromicSuffix extends Sequence1 {

  private final int mRadix;
  private Z mN = Z.ZERO;

  /**
   * Construct the palindrome sequence.
   * @param radix numeral base
   */
  protected PalindromicSuffix(final int radix) {
    mRadix = radix;
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mN.mod(mRadix) == 0) {
      return Z.ZERO;
    }
    final String suffix = mN.toString(mRadix);
    int overlap = suffix.length();
    while (!StringUtils.isPalindrome(suffix.substring(0, overlap))) {
      --overlap;
    }
    return new Z(new StringBuilder(suffix.substring(overlap)).reverse() + suffix, mRadix);
  }
}

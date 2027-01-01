package irvine.oeis.a307;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A307714 Product of digits is noncomposite.
 * @author Gregory Morse
 */
public class A307714 extends Sequence1 {

  private static final int[] PRIME_DIGITS = {2, 3, 5, 7};
  private Z mOnes = Z.ZERO;
  private Z mPlace = Z.ONE;
  private int mDigit = -1;

  @Override
  public Z next() {
    if (mDigit < 0) {
      mDigit = 0;
      return Z.ZERO;
    }
    if (mPlace.compareTo(mOnes) > 0) {
      mOnes = mOnes.multiply(10).add(1);
      mPlace = Z.ONE;
      return mOnes;
    }
    final Z res = mOnes.add(mPlace.multiply(PRIME_DIGITS[mDigit++] - 1));
    if (mDigit == PRIME_DIGITS.length) {
      mDigit = 0;
      mPlace = mPlace.multiply(10);
    }
    return res;
  }
}

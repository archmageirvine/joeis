package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A373448 10^n-th binary palindrome.
 * @author Gregory Morse
 */
public class A373448 extends Sequence0 {

  private Z mIndex = Z.ONE;

  @Override
  public Z next() {
    final Z index = mIndex;
    mIndex = mIndex.multiply(10);
    if (index.equals(Z.ONE)) {
      return Z.ZERO;
    }
    final int k = index.bitLength() - 2;
    final String bits = index.toString(2);
    final String prefix = "1" + bits.substring(2);
    final int width = index.testBit(k) ? k + 1 : k;
    return new Z(prefix + new StringBuilder(prefix.substring(0, width)).reverse(), 2);
  }
}

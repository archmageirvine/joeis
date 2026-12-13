package irvine.oeis.a107;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.Sequence1;

/**
 * A107227 Numbers having no odd terms in their Zeckendorf representation.
 * @author Gregory Morse
 */
public class A107227 extends Sequence1 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    Z digits = Z.ZERO;
    // The even Fibonacci numbers have indices 3, 6, 9, ... .
    for (int j = 0; j < mN.bitLength(); ++j) {
      if (mN.testBit(j)) {
        digits = digits.setBit(3 * j + 1);
      }
    }
    return Zeckendorf.decode(digits);
  }
}

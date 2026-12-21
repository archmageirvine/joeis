package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A374354 Irregular table T(n, k), n &gt;= 0, 0 &lt;= k &lt; A277561(n), read by rows; the n-th row lists the fibbinary numbers f &lt;= n such that n - f is also a fibbinary number whose binary expansion has no common 1's with that of f (where fibbinary numbers correspond to A003714).
 * @author Gregory Morse
 */
public class A374354 extends Sequence0 {

  private Z mN = Z.ZERO;
  private Z mK = Z.ZERO;

  // In each run of ones the summands alternate. The high bit of each run
  // is chosen by one bit of k, with the highest run most significant.
  static Z term(final Z n, final Z k) {
    Z result = Z.ZERO;
    int j = n.andNot(n.divide2()).bitCount();
    boolean take = false;
    for (int i = n.bitLength() - 1; i >= 0; --i) {
      if (n.testBit(i)) {
        take = n.testBit(i + 1) ? !take : k.testBit(--j);
        if (take) {
          result = result.setBit(i);
        }
      }
    }
    return result;
  }

  @Override
  public Z next() {
    final Z result = term(mN, mK);
    mK = mK.add(1);
    if (mK.bitLength() > mN.andNot(mN.divide2()).bitCount()) {
      mK = Z.ZERO;
      mN = mN.add(1);
    }
    return result;
  }
}

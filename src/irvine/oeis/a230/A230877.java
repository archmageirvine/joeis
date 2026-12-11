package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A230877 If n = Sum_{i=0..m} c(i)*2^i, c(i) = 0 or 1, then a(n) = Sum_{i=0..m} (m+1-i)*c(i).
 * @author Gregory Morse
 */
public class A230877 extends Sequence0 {

  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    final int length = mN.bitLength();
    long sum = 0;
    for (int k = 0; k < length; ++k) {
      if (mN.testBit(k)) {
        sum += length - k;
      }
    }
    return Z.valueOf(sum);
  }
}

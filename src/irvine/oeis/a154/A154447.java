package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A154447 Permutation of nonnegative integers induced by wreath recursion a=s(b,c), b=s(c,a), c=(c,c), starting from state b, rewriting bits from the second most significant bit toward the least significant end.
 * @author Gregory Morse
 */
public class A154447 extends Sequence0 {

  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    Z result = mN;
    boolean right = true;
    for (int k = mN.bitLength() - 2; k >= 0; --k) {
      result = result.flipBit(k);
      if (mN.testBit(k) != right) {
        break;
      }
      right = !right;
    }
    return result;
  }
}

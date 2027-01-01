package irvine.oeis.a263;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A263018 If n is the i-th positive integer with binary weight j, then a(n) is the j-th positive integer with binary weight i.
 * @author Gregory Morse
 */
public class A263018 extends Sequence1 {

  private final Sequence mRank = new A263017().skip();
  private long mN = 0;

  @Override
  public Z next() {
    Z res = Z.ONE.shiftLeft(mRank.next().intValueExact()).subtract(1);
    for (int k = Long.bitCount(++mN); k > 1; --k) {
      res = Functions.SWIZZLE.z(res);
    }
    return res;
  }
}

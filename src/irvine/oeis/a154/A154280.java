package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a004.A004001;

/**
 * A154280 List of pairs (a(n),b(n)): f(n) = A004001(n); a(n) = f(n) + a(n-1); b(n) = f(n)*b(n-1).
 * @author Gregory Morse
 */
public class A154280 extends Sequence0 {

  private final A004001 mH = new A004001();
  private Z mSum = Z.ZERO;
  private Z mProduct = Z.ONE;
  private boolean mFirst = true;

  @Override
  public Z next() {
    mFirst = !mFirst;
    if (mFirst) {
      final Z res = mProduct;
      final Z h = mH.next();
      mSum = mSum.add(h);
      mProduct = mProduct.multiply(h);
      return res;
    }
    return mSum;
  }
}

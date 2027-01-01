package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002808;

/**
 * A132996 a(n) = gcd(Sum_{k=1..n} c(k), Product_{j=1..n} c(j)), where c(k) is the k-th composite.
 * @author Gregory Morse
 */
public class A132996 extends Sequence1 {

  private final A002808 mComposites = new A002808();
  private Z mSum = Z.ZERO;
  private Z mProduct = Z.ONE;


  @Override
  public Z next() {
    final Z c = mComposites.next();
    mSum = mSum.add(c);
    mProduct = mProduct.multiply(c);
    return mProduct.gcd(mSum);
  }
}

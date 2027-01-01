package irvine.oeis.a110;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002808;

/**
 * A110957 a(n) = (Sum_{k=1..n} 1/c(k))*(Product_{j=1..n} c(j)), where c(j) is the j-th composite.
 * @author Gregory Morse
 */
public class A110957 extends Sequence1 {

  private final A002808 mComposites = new A002808();
  private Z mSum = Z.ZERO;
  private Z mProduct = Z.ONE;


  @Override
  public Z next() {
    final Z c = mComposites.next();
    mSum = mSum.multiply(c).add(mProduct);
    mProduct = mProduct.multiply(c);
    return mSum;
  }
}

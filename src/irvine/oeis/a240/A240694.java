package irvine.oeis.a240;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a027.A027750;

/**
 * A240694 Partial products of divisors of n, cf. A027750.
 * @author Gregory Morse
 */
public class A240694 extends Sequence1 {

  private final A027750 mDivisors = new A027750();
  private Z mProduct = Z.ONE;

  @Override
  public Z next() {
    final Z d = mDivisors.next();
    mProduct = d.isOne() ? d : mProduct.multiply(d);
    return mProduct;
  }
}

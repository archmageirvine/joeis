package irvine.oeis.a190;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A190668 a(n) = Product_{k&gt;=1} floor(n^(1/k)).
 * @author Gregory Morse
 */
public class A190668 extends Sequence1 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    Z prod = mN;
    for (int k = 2; k < mN.bitLength(); ++k) {
      prod = prod.multiply(mN.root(k));
    }
    return prod;
  }
}

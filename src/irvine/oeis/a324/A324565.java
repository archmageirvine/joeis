package irvine.oeis.a324;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A324565 a(n) = Product_{i=0..n, j=0..n} (C(i)+C(j)), where C(k) = Catalan(k) = A000108(k).
 * @author Gregory Morse
 */
public class A324565 extends Sequence0 {

  private int mN = -1;
  private Z mProduct = Z.ONE;

  @Override
  public Z next() {
    final Z c = Functions.CATALAN.z(++mN);
    Z row = Z.ONE;
    for (int k = 0; k < mN; ++k) {
      row = row.multiply(c.add(Functions.CATALAN.z(k)));
    }
    mProduct = mProduct.multiply(row.square()).multiply(c.multiply2());
    return mProduct;
  }
}

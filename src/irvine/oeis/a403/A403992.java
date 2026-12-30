package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403992 Number T(n,k) of Dyck paths of semilength n whose internal returns to the x-axis are encoded by the binary representation of k; triangle T(n,k), n&gt;=0, k=0..A011782(n)-1, read by rows.
 * @author Gregory Morse
 */
public class A403992 extends Sequence0 {

  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    // The leading bit marks the final return. Each block contributes a Catalan number.
    Z product = Z.ONE;
    int start = 0;
    for (int k = 0; k < mN.bitLength(); ++k) {
      if (mN.testBit(k)) {
        product = product.multiply(Functions.CATALAN.z(k - start));
        start = k + 1;
      }
    }
    return product;
  }
}

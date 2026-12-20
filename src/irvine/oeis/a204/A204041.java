package irvine.oeis.a204;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A204041 Square Gaussian integer factorial, product of all nonzero Gaussian integers a + b*i with -n &lt;= a,b &lt;= n.
 * @author Gregory Morse
 */
public class A204041 extends Sequence1 {

  private long mN = 0;
  private Z mProduct = Z.ONE;

  @Override
  public Z next() {
    ++mN;
    // One representative of each orbit under rotation by a quarter turn.
    // The four factors multiply to -(n+ki)^4. Pair conjugate orbits.
    Z layer = Z.valueOf(mN).pow(8).multiply(-4);
    for (long k = 1; k < mN; ++k) {
      layer = layer.multiply(Z.valueOf(mN * mN + k * k).pow(4));
    }
    mProduct = mProduct.multiply(layer);
    return mProduct;
  }
}

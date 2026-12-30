package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A130087 Denominator of product{k=1 to n} k^mu(k), where mu is the Moebius function A008683.
 * @author Gregory Morse
 */
public class A130087 extends Sequence1 {

  private Q mProduct = Q.ONE;
  private long mN = 0;

  @Override
  public Z next() {
    final int mu = Functions.MOBIUS.i(++mN);
    if (mu > 0) {
      mProduct = mProduct.multiply(mN);
    } else if (mu < 0) {
      mProduct = mProduct.divide(mN);
    }
    return mProduct.den();
  }
}

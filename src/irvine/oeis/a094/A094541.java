package irvine.oeis.a094;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A094541 Numerator of Product_{k=0..n} ((2*k+1)/(2*k+2))^((-1)^t(k)) where t(k)=A010060(k) (Thue-Morse sequence).
 * @author Gregory Morse
 */
public class A094541 extends Sequence0 {

  private long mN = -1;
  private Q mProd = Q.ONE;

  /**
   * Advance the partial product.
   * @return the new product
   */
  protected Q nextProduct() {
    final Q factor = new Q(2 * ++mN + 1, 2 * mN + 2);
    mProd = Functions.THUE_MORSE.i(mN) == 0 ? mProd.multiply(factor) : mProd.divide(factor);
    return mProd;
  }

  @Override
  public Z next() {
    return nextProduct().num();
  }
}

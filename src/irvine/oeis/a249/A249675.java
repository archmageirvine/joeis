package irvine.oeis.a249;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A249675 Multinomial coefficient (2+3+...+prime(n); 2,3,5,7,...,prime(n)) = A007504(n)! / A111180(n).
 * @author Gregory Morse
 */
public class A249675 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private Z mSum = Z.ZERO;
  private Z mProduct = Z.ONE;

  @Override
  public Z next() {
    final Z p = mPrimes.next();
    mSum = mSum.add(p);
    mProduct = mProduct.multiply(Binomial.binomial(mSum, p));
    return mProduct;
  }
}

package irvine.oeis.a230;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A230083 Smaller of two consecutive primes whose product of digits is equal and nonzero.
 * @author Gregory Morse
 */
public class A230083 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mP = 2;
  private long mProduct = 2;

  @Override
  public Z next() {
    while (true) {
      final long p = mP;
      final long prod = mProduct;
      mP = mPrime.nextPrime(p);
      mProduct = Functions.DIGIT_PRODUCT.l(mP);
      if (prod != 0 && prod == mProduct) {
        return Z.valueOf(p);
      }
    }
  }
}

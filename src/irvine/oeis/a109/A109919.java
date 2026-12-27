package irvine.oeis.a109;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A109919 a(1) = 1, then product of consecutive composite numbers sandwiched between primes.
 * @author Gregory Morse
 */
public class A109919 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private Z mP = Z.ONE;
  private Z mQ = Z.TWO;
  private boolean mGap = true;

  @Override
  public Z next() {
    mGap = !mGap;
    if (mGap) {
      return mP;
    }
    Z product = Z.ONE;
    for (Z k = mP.add(1); k.compareTo(mQ) < 0; k = k.add(1)) {
      product = product.multiply(k);
    }
    mP = mQ;
    mQ = mPrime.nextPrime(mQ);
    return product;
  }
}

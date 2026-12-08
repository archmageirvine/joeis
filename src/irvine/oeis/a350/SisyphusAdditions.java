package irvine.oeis.a350;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * The values obtained by adding a prime in the Sisyphus sequence.
 * @author Gregory Morse
 */
class SisyphusAdditions extends Sequence1 {

  private final Fast mPrimes = new Fast();
  private Z mPrime = Z.ONE;
  private Z mValue = Z.ONE;

  @Override
  public Z next() {
    // The primitive prime iterator uses the existing small-prime sieve.
    mPrime = mPrime.bitLength() < 63 ? Z.valueOf(mPrimes.nextPrime(mPrime.longValue())) : mPrimes.nextPrime(mPrime);
    mValue = mValue.shiftRight(mValue.getLowestSetBit()).add(mPrime);
    return mValue;
  }
}

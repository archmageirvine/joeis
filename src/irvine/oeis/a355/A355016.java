package irvine.oeis.a355;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.Sequence1;

/**
 * A355016 Least prime p such that the n smallest primitive roots modulo p are the first n primes.
 * @author Gregory Morse
 */
public class A355016 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mP = 3;
  private long mQ = 1;

  private boolean matches() {
    for (long q = 2; q <= mQ; q = mPrime.nextPrime(q)) {
      if (Functions.JACOBI.i(q, mP) != -1) {
        return false;
      }
    }
    if (!mPrime.isPrime(mP)) {
      return false;
    }
    for (long k = 2; k <= mQ; ++k) {
      if (mPrime.isPrime(k) != ZUtils.isPrimitiveRoot(Z.valueOf(k), Z.valueOf(mP))) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    // If 5 is primitive then p = +/-2 mod 5, so 2 primitive implies 32 is primitive.
    if (mQ >= 31) {
      return null;
    }
    mQ = mPrime.nextPrime(mQ);
    // Excluding 8 forces 3 | p-1. With 2 and 3 nonsquares this gives p = 19 mod 24.
    if (mQ == 11) {
      mP += (19 - mP % 24 + 24) % 24;
    }
    while (mP <= mQ || !matches()) {
      mP += mQ >= 11 ? 24 : 2;
    }
    return Z.valueOf(mP);
  }
}

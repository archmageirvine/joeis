package irvine.oeis.a166;

import java.math.BigInteger;

import irvine.factor.prime.Fast;
import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A166852 Numbers k such that k^k + 3 is prime.
 * @author Georg Fischer
 */
public class A166852 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private int mN = 0;

  private boolean is(final int k) {
    // Sieve out small factors before testing the full power.
    for (long p = 5; p < 1000000 && (k > 6 || p <= k); p = mPrime.nextPrime(p)) {
      if (LongUtils.modPow(k, k, p) == p - 3) {
        return false;
      }
    }
    return BigInteger.valueOf(k).pow(k).add(BigInteger.valueOf(3)).isProbablePrime(100);
  }

  @Override
  public Z next() {
    do {
      mN = Math.addExact(mN, 2);
    } while (mN % 3 == 0 || !is(mN));
    return Z.valueOf(mN);
  }
}

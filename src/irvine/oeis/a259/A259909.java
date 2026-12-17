package irvine.oeis.a259;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A259909 n-th Wieferich prime to base prime(n), i.e., primes p such that p is the n-th solution of the congruence (prime(n))^(p-1) == 1 (mod p^2).
 * @author Georg Fischer
 */
public class A259909 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private Z mBase = Z.ONE;
  private int mN = 0;

  @Override
  public Z next() {
    mBase = mPrime.nextPrime(mBase);
    int remaining = ++mN;
    Z p = Z.ONE;
    do {
      p = mPrime.nextPrime(p);
      if (mBase.modPow(p.subtract(1), p.square()).isOne()) {
        --remaining;
      }
    } while (remaining != 0);
    return p;
  }
}

package irvine.oeis.a130;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A130096 Primes prime(n) such that both of the numbers (prime(n+1)^2-prime(n)^2)/2 - 1 and (prime(n+1)^2-prime(n)^2)/2 + 1 are not primes.
 * @author Gregory Morse
 */
public class A130096 extends ConsecutiveSequence {

  @Override
  protected boolean condition() {
    final Z k = mTerms[(mCix + 1) & mMask].square().subtract(mTerms[mCix].square()).divide2();
    return mPrimeNo > 1 && !k.subtract(1).isProbablePrime() && !k.add(1).isProbablePrime();
  }
}

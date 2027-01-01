package irvine.oeis.a180;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A180951 Primes such that p(i)+p(i+1)+p(i+2) is a prime when all addends are taken modulo 10.
 * @author Gregory Morse
 */
public class A180951 extends ConsecutiveSequence {

  @Override
  protected boolean condition() {
    return mFastPrime.isPrime(mTerms[mCix].mod(10) + mTerms[(mCix + 1) & mMask].mod(10) + mTerms[(mCix + 2) & mMask].mod(10));
  }
}

package irvine.oeis.a127;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A127566 Primes p such that at least one of k-1, k+1 is prime, where k = absolute value of q^2 - p*r and p, q, r are consecutive primes.
 * @author Gregory Morse
 */
public class A127566 extends ConsecutiveSequence {

  @Override
  protected boolean condition() {
    final Z k = mTerms[(mCix + 1) & mMask].square().subtract(mTerms[mCix].multiply(mTerms[(mCix + 2) & mMask])).abs();
    return k.subtract(1).isProbablePrime() || k.add(1).isProbablePrime();
  }
}

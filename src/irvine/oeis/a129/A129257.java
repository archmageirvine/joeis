package irvine.oeis.a129;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A129257 Primes p such that k-1, k+1 are composite, where k = absolute value of q^2 - p*r and p, q, r are consecutive primes.
 * @author Gregory Morse
 */
public class A129257 extends ConsecutiveSequence {

  @Override
  protected boolean condition() {
    final Z k = mTerms[(mCix + 1) & mMask].square().subtract(mTerms[mCix].multiply(mTerms[(mCix + 2) & mMask])).abs();
    return k.compareTo(Z.TWO) > 0 && !k.subtract(1).isProbablePrime() && !k.add(1).isProbablePrime();
  }
}

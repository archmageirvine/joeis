package irvine.oeis.a339;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A339080 Smaller members of binary Ormiston prime pairs: two consecutive primes whose binary representations are anagrams of each other.
 * @author Gregory Morse
 */
public class A339080 extends ConsecutiveSequence {

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    return p.bitLength() == q.bitLength() && p.bitCount() == q.bitCount();
  }
}

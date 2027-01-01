package irvine.oeis.a275;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A275697 Primes p such that gcd(p-1, q-1) = q - p, where q is the next prime after p.
 * @author Gregory Morse
 */
public class A275697 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A275697() {
    super(1, 1, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    return p.subtract(1).gcd(q.subtract(1)).equals(q.subtract(p));
  }
}

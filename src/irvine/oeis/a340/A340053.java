package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A340053 First of three consecutive primes p,q,r such that p*q*r mod (p+q), p*q*r mod (p+r) and p*q*r mod (q+r) are all primes.
 * @author Gregory Morse
 */
public class A340053 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A340053() {
    super(1, 1, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    final Z r = mTerms[(mCix + 2) & mMask];
    final Z x = p.multiply(q).multiply(r);
    return x.mod(p.add(q)).isProbablePrime() && x.mod(p.add(r)).isProbablePrime() && x.mod(q.add(r)).isProbablePrime();
  }
}

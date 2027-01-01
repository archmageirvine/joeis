package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A341215 Primes p such that 2*p+3*q and 3*p+2*q are prime, where q is the next prime after p.
 * @author Gregory Morse
 */
public class A341215 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A341215() {
    super(1, 1, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    return p.multiply2().add(q.multiply(3)).isProbablePrime() && q.multiply2().add(p.multiply(3)).isProbablePrime();
  }
}

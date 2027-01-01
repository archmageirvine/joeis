package irvine.oeis.a349;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A349793 Primes which are the nearest integer to the harmonic mean of the previous prime and the following prime.
 * @author Gregory Morse
 */
public class A349793 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A349793() {
    super(1, 2, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    final Z r = mTerms[(mCix + 2) & mMask];
    return p.multiply(r).multiply(4).add(p).add(r).divide(p.add(r).multiply2()).equals(q);
  }
}

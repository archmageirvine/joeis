package irvine.oeis.a240;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A240621 Primes p such that p*q + 6 and p*q - 6 are primes where p and q are consecutive primes.
 * @author Gregory Morse
 */
public class A240621 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A240621() {
    super(1, 1, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    final Z x = p.multiply(q);
    return x.subtract(6).isProbablePrime() && x.add(6).isProbablePrime();
  }
}

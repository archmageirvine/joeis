package irvine.oeis.a130;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A130112 Primes prime(n) such that 10*prime(n)+prime(n+2) is not prime.
 * @author Gregory Morse
 */
public class A130112 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A130112() {
    super(1, 1, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z r = mTerms[(mCix + 2) & mMask];
    return !p.multiply(10).add(r).isProbablePrime();
  }
}

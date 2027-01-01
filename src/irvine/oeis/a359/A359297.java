package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A359297 Primes prime(k) such that ( 8*(prime(k-1) - prime(k-2)) ) | (prime(k)^2 - 1).
 * @author Gregory Morse
 */
public class A359297 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A359297() {
    super(1, 3, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    final Z r = mTerms[(mCix + 2) & mMask];
    return r.square().subtract(1).mod(q.subtract(p).multiply(8)).isZero();
  }
}

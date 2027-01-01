package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A360542 Primes prime(k) such that ( 9*(prime(k-1) - prime(k-2)) ) | (prime(k)^3 + 1).
 * @author Gregory Morse
 */
public class A360542 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A360542() {
    super(1, 3, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    final Z r = mTerms[(mCix + 2) & mMask];
    return r.pow(3).add(1).mod(q.subtract(p).multiply(9)).isZero();
  }
}

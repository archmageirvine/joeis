package irvine.oeis.a139;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A139811 Primes prime(n) such that prime(n)^2 - prime(n + 2)*prime(n - 2) &lt; 0.
 * @author Gregory Morse
 */
public class A139811 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A139811() {
    super(1, 3, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z r = mTerms[(mCix + 2) & mMask];
    final Z t = mTerms[(mCix + 4) & mMask];
    return r.square().compareTo(p.multiply(t)) < 0;
  }
}

package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A303112 Primes p such that (r-q)/(q-p) = 2 or 1/2, and p &lt; q &lt; r are three consecutive primes.
 * @author Gregory Morse
 */
public class A303112 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A303112() {
    super(1, 1, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    final Z r = mTerms[(mCix + 2) & mMask];
    final Z a = q.subtract(p);
    final Z b = r.subtract(q);
    return a.multiply2().equals(b) || b.multiply2().equals(a);
  }
}

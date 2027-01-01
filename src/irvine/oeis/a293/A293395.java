package irvine.oeis.a293;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A293395 The initial member of 5 consecutive primes whose arithmetic mean is the middle member.
 * @author Gregory Morse
 */
public class A293395 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A293395() {
    super(1, 1, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    final Z r = mTerms[(mCix + 2) & mMask];
    final Z s = mTerms[(mCix + 3) & mMask];
    final Z t = mTerms[(mCix + 4) & mMask];
    return p.add(q).add(s).add(t).equals(r.multiply(4));
  }
}

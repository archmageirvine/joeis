package irvine.oeis.a185;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A185936 First of a run of 3 or more consecutive primes which all equal 1 (mod 3).
 * @author Gregory Morse
 */
public class A185936 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A185936() {
    super(1, 1, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    final Z r = mTerms[(mCix + 2) & mMask];
    return p.mod(3) == 1 && q.mod(3) == 1 && r.mod(3) == 1;
  }
}

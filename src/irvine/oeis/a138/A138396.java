package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A138396 Primes p such that the left prime neighbors p1, p2 of p as well as the right prime neighbors q1, q2 of p form twin prime pairs and the sum p1 + p2 + p + q1 + q2 is also prime.
 * @author Gregory Morse
 */
public class A138396 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A138396() {
    super(1, 3, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    final Z r = mTerms[(mCix + 2) & mMask];
    final Z s = mTerms[(mCix + 3) & mMask];
    final Z t = mTerms[(mCix + 4) & mMask];
    return p.add(2).equals(q) && s.add(2).equals(t) && p.add(q).add(r).add(s).add(t).isProbablePrime();
  }
}

package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A354284 The first of four consecutive primes p1, p2, p3, p4 such that (p4-p3)*(p2-p1) = (p3-p2)^2.
 * @author Gregory Morse
 */
public class A354284 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A354284() {
    super(1, 1, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    final Z r = mTerms[(mCix + 2) & mMask];
    final Z s = mTerms[(mCix + 3) & mMask];
    return s.subtract(r).multiply(q.subtract(p)).equals(r.subtract(q).square());
  }
}

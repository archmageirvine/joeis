package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A384603 Primes preceded and followed by gaps whose quotient (value greater or equal to 1) is less than 2.
 * @author Gregory Morse
 */
public class A384603 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A384603() {
    super(1, 2, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    final Z r = mTerms[(mCix + 2) & mMask];
    final Z a = q.subtract(p);
    final Z b = r.subtract(q);
    return a.compareTo(b.multiply2()) < 0 && b.compareTo(a.multiply2()) < 0;
  }
}

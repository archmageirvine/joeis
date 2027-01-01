package irvine.oeis.a129;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A129592 The smallest in a triple of three consecutive primes such that the ceiling of the square root of their sums-of-squares is prime.
 * @author Gregory Morse
 */
public class A129592 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A129592() {
    super(1, 1, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    final Z r = mTerms[(mCix + 2) & mMask];
    final Z[] a = p.square().add(q.square()).add(r.square()).sqrtAndRemainder();
    return (a[1].isZero() ? a[0] : a[0].add(1)).isProbablePrime();
  }
}

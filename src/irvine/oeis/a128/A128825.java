package irvine.oeis.a128;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A128825 Primes p such that q = p+d (with d &gt;= 6) is the next prime and both p and q are Sophie Germain primes.
 * @author Gregory Morse
 */
public class A128825 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A128825() {
    super(1, 1, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    return q.subtract(p).compareTo(Z.SIX) >= 0 && p.multiply2().add(1).isProbablePrime() && q.multiply2().add(1).isProbablePrime();
  }
}

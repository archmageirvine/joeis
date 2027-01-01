package irvine.oeis.a168;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A168556 Smallest primes p = p(k) with (p(k)+p(k+1)+p(k+2))/15 an integer.
 * @author Gregory Morse
 */
public class A168556 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A168556() {
    super(1, 1, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    final Z r = mTerms[(mCix + 2) & mMask];
    return p.add(q).add(r).mod(15) == 0;
  }
}

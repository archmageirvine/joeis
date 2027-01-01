package irvine.oeis.a179;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A179208 Primes prime(k) such that 2*prime(k) = prime(k-2) + prime(k+2).
 * @author Gregory Morse
 */
public class A179208 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A179208() {
    super(1, 3, 8);
  }

  @Override
  protected boolean condition() {
    return mTerms[mCix].add(mTerms[(mCix + 4) & mMask]).equals(mTerms[(mCix + 2) & mMask].multiply2());
  }
}

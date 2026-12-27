package irvine.oeis.a332;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A332676 Prime numbers p_k such that p_k == 3 (mod 10) and p_(k+1) == 3 (mod 10).
 * @author Gregory Morse
 */
public class A332676 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A332676() {
    super(1, 1, 4);
  }

  @Override
  protected boolean condition() {
    return mTerms[mCix].mod(10) == 3 && mTerms[(mCix + 1) & mMask].mod(10) == 3;
  }
}

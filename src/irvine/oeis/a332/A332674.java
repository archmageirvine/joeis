package irvine.oeis.a332;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A332674 Prime numbers p_k such that p_k == 1 (mod 10) and p_(k+1) == 9 (mod 10).
 * @author Gregory Morse
 */
public class A332674 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A332674() {
    super(1, 1, 4);
  }

  @Override
  protected boolean condition() {
    return mTerms[mCix].mod(10) == 1 && mTerms[(mCix + 1) & mMask].mod(10) == 9;
  }
}

package irvine.oeis.a330;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A330366 Prime numbers p_k such that p_k == 1 (mod 10) and p_(k+1) == 1 (mod 10).
 * @author Gregory Morse
 */
public class A330366 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A330366() {
    super(1, 1, 4);
  }

  @Override
  protected boolean condition() {
    return mTerms[mCix].mod(10) == 1 && mTerms[(mCix + 1) & mMask].mod(10) == 1;
  }
}

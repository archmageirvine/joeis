package irvine.oeis.a331;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A331555 Prime numbers p_k such that p_k == 1 (mod 10) and p_(k+1) == 3 (mod 10).
 * @author Gregory Morse
 */
public class A331555 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A331555() {
    super(1, 1, 4);
  }

  @Override
  protected boolean condition() {
    return mTerms[mCix].mod(10) == 1 && mTerms[(mCix + 1) & mMask].mod(10) == 3;
  }
}

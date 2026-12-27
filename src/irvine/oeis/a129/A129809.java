package irvine.oeis.a129;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A129809 Lesser of consecutive prime pairs whose last digits differ by 2.
 * @author Gregory Morse
 */
public class A129809 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A129809() {
    super(1, 1, 4);
  }

  @Override
  protected boolean condition() {
    return Math.abs(mTerms[mCix].mod(10) - mTerms[(mCix + 1) & mMask].mod(10)) == 2;
  }
}

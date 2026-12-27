package irvine.oeis.a129;

import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A129812 Lesser of consecutive prime pairs whose last digits differ by 6.
 * @author Gregory Morse
 */
public class A129812 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A129812() {
    super(2, 1, 4);
  }

  @Override
  protected boolean condition() {
    return Math.abs(mTerms[mCix].mod(10) - mTerms[(mCix + 1) & mMask].mod(10)) == 6;
  }
}

package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A117300 Consider all pairs (p,q) of consecutive primes such that p and q both have k digits and q-p = k; sequence lists the values of q.
 * @author Gregory Morse
 */
public class A117300 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A117300() {
    super(1, 2, 8);
  }

  @Override
  protected boolean condition() {
    final int digits = Functions.DIGIT_LENGTH.i(mTerms[mCix]);
    return mDiffs[(mCix + 1) & mMask] == digits && Functions.DIGIT_LENGTH.i(mTerms[(mCix + 1) & mMask]) == digits;
  }
}

package irvine.oeis.a209;

import irvine.math.function.Functions;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A209875 Primes p such that p and p+18 are consecutive primes with equal digital sum.
 * @author Gregory Morse
 */
public class A209875 extends ConsecutiveSequence {

  @Override
  protected boolean condition() {
    return mDiffs[(mCix + 1) & mMask] == 18 && Functions.DIGIT_SUM.l(mTerms[mCix]) == Functions.DIGIT_SUM.l(mTerms[(mCix + 1) & mMask]);
  }
}

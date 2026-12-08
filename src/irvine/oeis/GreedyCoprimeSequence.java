package irvine.oeis;

import java.util.BitSet;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Greedy sequences with coprimality rules on earlier terms.
 * @author Gregory Morse
 */
public class GreedyCoprimeSequence extends Sequence1 {

  /** Rule used to select the next unused integer. */
  protected enum Rule {
    SKIP_SUCCESSOR, SECOND_PREVIOUS, PRIME_SWITCH
  }

  /** Value to emit after performing a step. */
  protected enum Measure {
    TERM, LEAST_BEFORE, LEAST_AFTER
  }

  private final Rule mRule;
  private final Measure mMeasure;
  private final BitSet mUsed = new BitSet();
  private final Fast mPrime = new Fast();
  private int mOlder = 0;
  private int mPrevious = 0;
  private int mLeast = 1;

  /**
   * Construct the required greedy sequence.
   * @param rule selection rule
   * @param measure value to return
   */
  protected GreedyCoprimeSequence(final Rule rule, final Measure measure) {
    mRule = rule;
    mMeasure = measure;
  }

  private int candidate() {
    if (mPrevious == 0) {
      return 1;
    }
    if (mPrevious == 1 && mRule != Rule.SKIP_SUCCESSOR) {
      return 2;
    }
    final int anchor = mRule == Rule.SECOND_PREVIOUS ? mOlder : mPrevious;
    final boolean coprime = mRule != Rule.PRIME_SWITCH || mPrime.isPrime(anchor);
    int k = mLeast;
    while ((Functions.GCD.i(anchor, k) == 1) != coprime
      || (mRule == Rule.SKIP_SUCCESSOR && k == (long) anchor + 1)) {
      k = mUsed.nextClearBit(Math.incrementExact(k));
    }
    return k;
  }

  @Override
  public Z next() {
    final int k = candidate();
    final int oldLeast = mLeast;
    mUsed.set(k);
    mLeast = mUsed.nextClearBit(mLeast);
    mOlder = mPrevious;
    mPrevious = k;
    switch (mMeasure) {
      case LEAST_BEFORE:
        return Z.valueOf(oldLeast);
      case LEAST_AFTER:
        return Z.valueOf(mLeast);
      default:
        return Z.valueOf(k);
    }
  }
}

package irvine.oeis;

import irvine.factor.prime.Fast;
import irvine.factor.prime.Prime;
import irvine.math.z.Z;

/**
 * Sisyphus sequences with a fixed or advancing prime divisor.
 * @author Gregory Morse
 */
public class SisyphusSequence extends Sequence1 {

  private final Prime mPrimes = new Fast();
  private final boolean mAdvance;
  private final boolean mRestart;
  private Z mDivisor = Z.TWO;
  private Z mAddend = Z.ONE;
  private Z mValue;
  private boolean mDivided = false;

  /**
   * Construct the sequence.
   * @param advance whether the division prime advances after a run of divisions
   * @param restart whether to restart the addition primes after such a run
   */
  protected SisyphusSequence(final boolean advance, final boolean restart) {
    mAdvance = advance;
    mRestart = restart;
  }

  @Override
  public Z next() {
    if (mValue == null) {
      mValue = Z.ONE;
    } else if (mValue.mod(mDivisor).isZero()) {
      mValue = mValue.divide(mDivisor);
      mDivided = true;
    } else {
      if (mDivided && mAdvance) {
        mDivisor = mPrimes.nextPrime(mDivisor);
        if (mRestart) {
          mAddend = Z.ONE;
        }
      }
      mDivided = false;
      mAddend = mPrimes.nextPrime(mAddend);
      mValue = mValue.add(mAddend);
    }
    return mValue;
  }
}

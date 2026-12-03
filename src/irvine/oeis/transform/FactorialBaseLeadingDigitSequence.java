package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * The most significant factorial-base digit of each term of a nonnegative sequence.
 * @author Gregory Morse
 */
public class FactorialBaseLeadingDigitSequence extends AbstractSequence {

  private final Sequence mSequence;
  private long mOrder = 1;
  private Z mLower = Z.ONE;
  private Z mUpper = Z.TWO;

  /**
   * Construct the transform.
   * @param offset first sequence index
   * @param sequence sequence to transform
   */
  public FactorialBaseLeadingDigitSequence(final int offset, final Sequence sequence) {
    super(offset);
    mSequence = sequence;
  }

  @Override
  public Z next() {
    final Z n = mSequence.next();
    if (n.signum() < 0) {
      throw new IllegalArgumentException("Factorial-base digits require a nonnegative argument");
    }
    if (n.isZero()) {
      return Z.ZERO;
    }
    // Bracket n between consecutive factorials, retaining the bracket for the next term.
    while (mUpper.compareTo(n) <= 0) {
      mLower = mUpper;
      mUpper = mLower.multiply(++mOrder + 1);
    }
    while (mLower.compareTo(n) > 0) {
      mUpper = mLower;
      mLower = mLower.divide(mOrder--);
    }
    return n.divide(mLower);
  }
}

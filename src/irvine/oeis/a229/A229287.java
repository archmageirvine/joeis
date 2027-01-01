package irvine.oeis.a229;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A229287 Least k such that the numerator of the continued fraction [1,..,1,k] (n 1s) is prime.
 * @author Gregory Morse
 */
public class A229287 extends Sequence1 {

  private final int mDigit;
  private Z mPrevious = Z.ZERO;
  private Z mCurrent = Z.ONE;

  /**
   * Construct the sequence.
   * @param digit repeated partial quotient
   */
  protected A229287(final int digit) {
    mDigit = digit;
  }

  /** Construct the sequence. */
  public A229287() {
    this(1);
  }

  @Override
  public Z next() {
    final Z next = mCurrent.multiply(mDigit).add(mPrevious);
    mPrevious = mCurrent;
    mCurrent = next;
    long k = 1;
    while (!mCurrent.multiply(k).add(mPrevious).isProbablePrime()) {
      ++k;
    }
    return Z.valueOf(k);
  }
}

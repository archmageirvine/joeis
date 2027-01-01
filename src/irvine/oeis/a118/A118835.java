package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001358;

/**
 * A118835 Numerators of n-th convergent to continued fraction with semiprime terms.
 * @author Gregory Morse
 */
public class A118835 extends Sequence1 {

  private final A001358 mSemiprimes = new A001358();
  private Z mPrevious;
  private Z mCurrent;

  /**
   * Construct the convergents.
   * @param numerator true for numerators, false for denominators
   */
  protected A118835(final boolean numerator) {
    mPrevious = numerator ? Z.ZERO : Z.ONE;
    mCurrent = numerator ? Z.ONE : Z.ZERO;
  }

  /** Construct the sequence. */
  public A118835() {
    this(true);
  }

  @Override
  public Z next() {
    final Z next = mSemiprimes.next().multiply(mCurrent).add(mPrevious);
    mPrevious = mCurrent;
    mCurrent = next;
    return next;
  }
}

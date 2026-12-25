package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Numerators or denominators of the certified convergents of an irrational real.
 * @author Gregory Morse
 */
public class CertifiedConvergentSequence extends AbstractSequence {
  private final CertifiedContinuedFractionSequence mFraction;
  private Z mPrevious;
  private Z mCurrent;

  /**
   * Construct the convergents.
   * @param offset sequence offset
   * @param x underlying positive irrational number
   * @param numerator true for numerators, false for denominators
   */
  protected CertifiedConvergentSequence(final int offset, final CR x, final boolean numerator) {
    super(offset);
    mFraction = new CertifiedContinuedFractionSequence(0, x);
    mPrevious = numerator ? Z.ZERO : Z.ONE;
    mCurrent = numerator ? Z.ONE : Z.ZERO;
  }

  @Override
  public Z next() {
    final Z next = mFraction.next().multiply(mCurrent).add(mPrevious);
    mPrevious = mCurrent;
    mCurrent = next;
    return next;
  }
}

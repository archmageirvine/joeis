package irvine.oeis.cons;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.base.DigitSequence;

/**
 * Numerators or denominators of convergents to a decimal concatenation.
 * @author Gregory Morse
 */
public class ConcatenationConvergents extends AbstractSequence {

  private final Sequence mCf;
  private Z mPrev;
  private Z mCurrent;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param seq nonnegative integers to concatenate after the decimal point
   * @param numerator true for numerators, false for denominators
   * @param skipZero omit the initial convergent 0/1
   */
  public ConcatenationConvergents(final int offset, final Sequence seq, final boolean numerator, final boolean skipZero) {
    super(offset);
    final DigitSequence digits = new DigitSequence(1, seq) { };
    mCf = new CertifiedContinuedFractionSequence(0, DecimalExpansionSequence.create(digits).getCR());
    mPrev = numerator ? Z.ZERO : Z.ONE;
    mCurrent = numerator ? Z.ONE : Z.ZERO;
    if (skipZero) {
      step();
    }
  }

  private Z step() {
    final Z next = mCurrent.multiply(mCf.next()).add(mPrev);
    mPrev = mCurrent;
    mCurrent = next;
    return next;
  }

  @Override
  public Z next() {
    return step();
  }
}

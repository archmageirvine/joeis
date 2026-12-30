package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.z.Z;

/**
 * Continued fractions for sums of linearly many individually rounded terms
 * per bit of precision.
 * @author Gregory Morse
 */
public class GuardedContinuedFractionSequence extends CertifiedContinuedFractionSequence {

  /**
   * Construct the continued fraction.
   * @param offset first sequence index
   * @param sum the positive sum
   */
  protected GuardedContinuedFractionSequence(final int offset, final CR sum) {
    super(offset, new CR() {
      @Override
      protected Z approximate(final int precision) {
        final int guard = 6 + Z.valueOf(precision).abs().bitLength();
        return scale(sum.getApprox(precision - guard), -guard);
      }
    });
  }
}

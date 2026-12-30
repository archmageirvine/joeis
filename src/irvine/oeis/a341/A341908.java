package irvine.oeis.a341;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A341908 Decimal expansion of Integral_{x=0..1} x/(exp(x)-1) dx.
 * @author Gregory Morse
 */
public class A341908 extends DecimalExpansionSequence {

  /**
   * Dilogarithm in the interior of the unit disk.
   * @param x argument of absolute value at most 7/8
   * @return Li_2(x)
   */
  public static CR dilog(final CR x) {
    final CR value = CrFunctions.POLYLOG.cr(2, x);
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        // Allow for rounding in the powers and the remaining geometric tail
        // when the first term vanishes at the working precision.
        final int bits = Math.max(0, -precision);
        final int work = -bits - 12 - (Integer.SIZE - Integer.numberOfLeadingZeros(bits));
        return scale(value.getApprox(work), work - precision);
      }
    };
  }

  /** Construct the sequence. */
  public A341908() {
    super(0, dilog(CR.ONE.subtract(CR.E.inverse())));
  }
}

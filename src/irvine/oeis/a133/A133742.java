package irvine.oeis.a133;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A133742 Decimal expansion of cap height for a unit-radius circle at which the area of the circular segment equals 1/4 that of the entire circle.
 * @author Gregory Morse
 */
public class A133742 extends DecimalExpansionSequence {

  private static CR value() {
    // At height h = 1 - x the segment has area acos(x) - x*sqrt(1-x^2).
    return CR.ONE.subtract(new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        final CR angle = CR.PI.divide(4).add(x.multiply(CR.ONE.subtract(x.square()).sqrt()));
        // Reduce the argument to shorten the high-precision cosine series.
        CR c = angle.shiftRight(80).cos();
        for (int k = 0; k < 80; ++k) {
          c = c.square().shiftLeft(1).subtract(CR.ONE);
        }
        return x.subtract(c);
      }
    }.inverseMonotone(CR.ZERO, CR.ONE.divide(2)).execute(CR.ZERO));
  }

  /** Construct the sequence. */
  public A133742() {
    super(0, value());
  }
}

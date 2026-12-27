package irvine.oeis.a391;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A391400 Decimal expansion of the real solution of 2*sqrt(1-h^2) - Pi*h + 2*h*arcsin(h) = 1.
 * @author Gregory Morse
 */
public class A391400 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A391400() {
    // Substitute h = cos(x).
    super(0, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.sin().subtract(x.multiply(x.cos())).multiply(2).subtract(1);
      }
    }.inverseMonotone(CR.ONE, CR.HALF_PI).execute(CR.ZERO).cos());
  }
}

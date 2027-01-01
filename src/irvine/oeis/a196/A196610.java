package irvine.oeis.a196;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A196610 Decimal expansion of the positive number c for which the curve y = c*cos(x) is tangent to the curve y = 1/x, and 0 &lt; x &lt; 2*Pi.
 * @author Gregory Morse
 */
public class A196610 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A196610() {
    super(1, value(abscissa()));
  }

  static CR abscissa() {
    return new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.multiply(x.tan()).subtract(1);
      }
    }.inverseMonotone(CR.valueOf(8).divide(10), CR.valueOf(9).divide(10)).execute(CR.ZERO);
  }

  private static CR value(final CR x) {
    return x.multiply(x.cos()).inverse();
  }
}

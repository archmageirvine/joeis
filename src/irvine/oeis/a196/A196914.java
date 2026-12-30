package irvine.oeis.a196;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A196914 Decimal expansion of the number c for which the curve y=1/(1+x^2) is tangent to the curve y=c*cos(x), and 0 &lt; x &lt; 2*Pi.
 * @author Gregory Morse
 */
public class A196914 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A196914() {
    super(0, value(abscissa()));
  }

  static CR abscissa() {
    return new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.square().add(1).multiply(x.tan()).subtract(x.multiply(2));
      }
    }.inverseMonotone(CR.valueOf(7).divide(10), CR.valueOf(8).divide(10)).execute(CR.ZERO);
  }

  private static CR value(final CR x) {
    return x.square().add(1).multiply(x.cos()).inverse();
  }
}

package irvine.oeis.a196;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A196832 Decimal expansion of the number c for which the curve y=1/(1+x^2) is tangent to the curve y=c*sin(x), and 0 &lt; x &lt; 2*Pi.
 * @author Gregory Morse
 */
public class A196832 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A196832() {
    super(0, value(abscissa()));
  }

  static CR abscissa() {
    return new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.square().add(1).add(x.multiply(2).multiply(x.tan()));
      }
    }.inverseMonotone(CR.valueOf(22).divide(10), CR.valueOf(23).divide(10)).execute(CR.ZERO);
  }

  private static CR value(final CR x) {
    return x.square().add(1).multiply(x.sin()).inverse();
  }
}

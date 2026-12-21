package irvine.oeis.a197;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197002 Decimal expansion of xo, where P=(xo,yo) is the point nearest O=(0,0) in which a line y=mx meets the curve y=cos(x+Pi/4) orthogonally.
 * @author Gregory Morse
 */
public class A197002 extends DecimalExpansionSequence {

  // The normal passes through the origin when 2x = sin(2(x + shift)).
  static CR abscissa(final CR shift) {
    return new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.multiply(2).subtract(x.add(shift).multiply(2).sin());
      }
    }.inverseMonotone(CR.ZERO, CR.ONE).execute(CR.ZERO);
  }

  /** Construct the sequence. */
  public A197002() {
    super(0, abscissa(CR.PI.divide(4)));
  }
}

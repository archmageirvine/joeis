package irvine.oeis.a197;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197000 Decimal expansion of xo, where P=(xo,yo) is the point nearest O=(0,0) in which a line y=mx meets the curve y=1+cos(x) orthogonally.
 * @author Gregory Morse
 */
public class A197000 extends DecimalExpansionSequence {

  static CR abscissa() {
    return new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.subtract(x.sin().multiply(CR.ONE.add(x.cos())));
      }
    }.inverseMonotone(CR.ONE, CR.HALF_PI).execute(CR.ZERO);
  }

  /** Construct the sequence. */
  public A197000() {
    super(1, abscissa());
  }
}

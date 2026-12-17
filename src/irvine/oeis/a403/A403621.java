package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A403621 Decimal expansion of the lesser of two values of x satisfying 5*x^2 = tan(x) and 0 &lt; x &lt; Pi/2.
 * @author Sean A. Irvine
 */
public class A403621 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A403621() {
    super(0, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.square().multiply(5).subtract(x.tan());
      }
    }.inverseMonotone(CR.valueOf(0.2), CR.valueOf(0.3)).execute(CR.ZERO));
  }
}

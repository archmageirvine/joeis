package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A403622 Decimal expansion of the lesser of two values of x satisfying 6*x^2 = tan(x) and 0 &lt; x &lt; Pi/2.
 * @author Sean A. Irvine
 */
public class A403622 extends DecimalExpansionSequence {

  private static final ComputableReals REALS = ComputableReals.SINGLETON;

  /** Construct the sequence. */
  public A403622() {
    super(0, new UnaryCrFunction() {
      @Override 
      public CR execute(final CR x) {
        return CR.SIX.multiply(x.square()).subtract(REALS.tan(x));
      }
    }.inverseMonotone(CR.valueOf(0.16), CR.valueOf(0.18)).execute(CR.ZERO));
  }
}

package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A403620 allocated for Zedan Soorya.
 * @author Sean A. Irvine
 */
public class A403620 extends DecimalExpansionSequence {

  private static final ComputableReals REALS = ComputableReals.SINGLETON;

  /** Construct the sequence. */
  public A403620() {
    super(0, new UnaryCrFunction() {
      @Override 
      public CR execute(final CR x) {
        return CR.SEVEN.multiply(x.square()).subtract(REALS.tan(x));
      }
    }.inverseMonotone(CR.valueOf(0.14), CR.valueOf(0.16)).execute(CR.ZERO));
  }
}

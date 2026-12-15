package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A400898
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

package irvine.oeis.a395;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A395688 Decimal expansion the real positive solution of the equation 1 - 1/(exp(x) - 1) - (1 + 1/x)/exp(x) = 0.
 * @author Gregory Morse
 */
public class A395688 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A395688() {
    super(1, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return CR.ONE.subtract(x.exp().subtract(1).inverse()).subtract(x.inverse().add(1).divide(x.exp()));
      }
    }.inverseMonotone(CR.ONE, CR.TWO).execute(CR.ZERO));
  }
}

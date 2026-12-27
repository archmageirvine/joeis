package irvine.oeis.a333;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A333761 Decimal expansion of root of the equation LambertW(r) = 1 - r.
 * @author Gregory Morse
 */
public class A333761 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A333761() {
    super(0, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return CR.ONE.subtract(x).multiply(CR.ONE.subtract(x).exp()).subtract(x);
      }
    }.inverseMonotone(CR.ZERO, CR.ONE).execute(CR.ZERO));
  }
}

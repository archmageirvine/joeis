package irvine.oeis.a387;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A387102 Decimal expansion of the largest real solution to e^x = x^3.
 * @author Gregory Morse
 */
public class A387102 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A387102() {
    super(1, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.log().multiply(3).subtract(x);
      }
    }.inverseMonotone(CR.FOUR, CR.FIVE).execute(CR.ZERO));
  }
}

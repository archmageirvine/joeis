package irvine.oeis.a387;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A387101 Decimal expansion of the smallest real solution to e^x = x^3.
 * @author Gregory Morse
 */
public class A387101 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A387101() {
    super(1, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.log().multiply(3).subtract(x);
      }
    }.inverseMonotone(CR.ONE, CR.TWO).execute(CR.ZERO));
  }
}

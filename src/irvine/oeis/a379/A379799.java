package irvine.oeis.a379;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A379799 Decimal expansion of solution to 2^x + x = 5.
 * @author Gregory Morse
 */
public class A379799 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A379799() {
    super(1, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return CR.TWO.pow(x).add(x).subtract(5);
      }
    }.inverseMonotone(CR.ONE, CR.TWO).execute(CR.ZERO));
  }
}

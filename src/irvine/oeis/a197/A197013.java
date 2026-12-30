package irvine.oeis.a197;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197013 Decimal expansion of the shortest distance from x axis through (1,4) to y axis.
 * @author Gregory Morse
 */
public class A197013 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A197013() {
    super(1, CR.ONE.add(new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.pow(3);
      }
    }.inverseMonotone(CR.TWO, CR.THREE).execute(CR.valueOf(16))).pow(3).sqrt());
  }
}

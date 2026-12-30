package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.a030.A030178;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A265131 Decimal expansion of positive x satisfying x^(x^x) = LambertW(1).
 * @author Gregory Morse
 */
public class A265131 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A265131() {
    super(0, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.pow(x.pow(x));
      }
    }.inverseMonotone(CR.ONE_THIRD, CR.HALF).execute(new A030178().getCR()));
  }
}

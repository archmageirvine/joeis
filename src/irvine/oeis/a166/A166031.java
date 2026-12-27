package irvine.oeis.a166;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A166031 Continued fraction expansion for x so that the sine integral of x is 1.
 * @author Gregory Morse
 */
public class A166031 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A166031() {
    super(0, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return CrFunctions.SI.cr(x);
      }
    }.inverseMonotone(CR.ONE, CR.TWO).execute(CR.ONE));
  }
}

package irvine.oeis.a094;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;

/**
 * A094689 Decimal expansion of (1+(1+(1+...)^(1/e))^(1/e))^(1/e).
 * @author Gregory Morse
 */
public class A094689 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A094689() {
    super(new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.pow(CR.E).subtract(x).subtract(1);
      }
    }.inverseMonotone(CR.ONE, CR.TWO).execute(CR.ZERO));
  }
}

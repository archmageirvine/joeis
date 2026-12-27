package irvine.oeis.a399;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A399273 Decimal expansion of the positive root of exp(x) = 1 + 1/x.
 * @author Gregory Morse
 */
public class A399273 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A399273() {
    super(0, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.exp().subtract(1).subtract(x.inverse());
      }
    }.inverseMonotone(CR.HALF, CR.ONE).execute(CR.ZERO));
  }
}

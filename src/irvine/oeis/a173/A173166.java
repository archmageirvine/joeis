package irvine.oeis.a173;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.KhinchinPowerMean;

/**
 * A173166 Decimal expansion of the solution x to x^x = Khinchin's constant.
 * @author Gregory Morse
 */
public class A173166 extends DecimalExpansionSequence {

  private static CR root() {
    return new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.multiply(x.log());
      }
    }.inverseMonotone(CR.ONE, CR.TWO).execute(KhinchinPowerMean.geometricMean().log());
  }

  /** Construct the sequence. */
  public A173166() {
    super(1, root());
  }
}

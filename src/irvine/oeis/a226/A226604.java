package irvine.oeis.a226;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A226604 Decimal expansion of the maximum value reached by the function x-x^2+x^2 log(x) in the interval [0,1].
 * @author Gregory Morse
 */
public class A226604 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A226604() {
    super(0, maximum(new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.log().multiply(x).multiply(2).subtract(x).add(1);
      }
    }.inverseMonotone(CR.ONE.divide(5), CR.HALF).execute(CR.ZERO)));
  }

  private static CR maximum(final CR x) {
    return x.multiply(CR.ONE.subtract(x)).divide(2);
  }
}

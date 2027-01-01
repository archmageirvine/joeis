package irvine.oeis.a212;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A212480 Decimal expansion of the argument of infinite power tower of i.
 * @author Gregory Morse
 */
public class A212480 extends DecimalExpansionSequence {

  /**
   * Argument of the fixed point z = exp(i x z) on the principal branch.
   * @param x positive parameter
   * @return the argument for 0 &lt; x &lt;= Pi/2
   */
  public static CR angle(final CR x) {
    return new UnaryCrFunction() {
      @Override
      public CR execute(final CR b) {
        return b.multiply(b.multiply(b.tan()).exp()).divide(b.cos());
      }
    }.inverseMonotone(CR.ZERO, CR.ONE).execute(x);
  }

  /** Construct the sequence. */
  public A212480() {
    super(0, angle(CR.HALF_PI));
  }
}

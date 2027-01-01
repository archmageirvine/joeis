package irvine.oeis.a238;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A238261 Decimal expansion of a constant related to A187235.
 * @author Gregory Morse
 */
public class A238261 extends DecimalExpansionSequence {

  // The solution y > 2 is -2 times the lower real branch of W at -1/(2 sqrt(e)).
  private static final CR Y = new UnaryCrFunction() {
    @Override
    public CR execute(final CR y) {
      return y.subtract(CR.ONE).subtract(y.log().multiply(2));
    }
  }.inverseMonotone(CR.TWO, CR.FOUR).execute(CR.ZERO);

  /** Construct the sequence. */
  public A238261() {
    super(1, Y.square().divide(Y.subtract(CR.ONE)));
  }
}

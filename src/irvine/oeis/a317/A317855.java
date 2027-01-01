package irvine.oeis.a317;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A317855 Decimal expansion of a constant related to the asymptotics of A122400.
 * @author Gregory Morse
 */
public class A317855 extends DecimalExpansionSequence {

  // Put t = 1/r and eliminate W using W(x) exp(W(x)) = x.
  private static final CR T = new UnaryCrFunction() {
    @Override
    public CR execute(final CR t) {
      return t.subtract(CR.ONE.add(t.exp()).multiply(CR.ONE.add(t.negate().exp()).log()));
    }
  }.inverseMonotone(CR.ONE, CR.TWO).execute(CR.ZERO);

  /** Construct the sequence. */
  public A317855() {
    super(1, CR.ONE.add(T.exp()).divide(T.square()));
  }
}

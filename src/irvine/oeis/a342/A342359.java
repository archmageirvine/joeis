package irvine.oeis.a342;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A342359 Decimal expansion of arctan(sqrt(Omega)), where Omega=LambertW(1) is the Omega constant.
 * @author Gregory Morse
 */
public class A342359 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A342359() {
    super(0, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        final CR t = x.tan().square();
        return t.multiply(t.exp());
      }
    }.inverseMonotone(CR.ZERO, CR.ONE).execute(CR.ONE));
  }
}

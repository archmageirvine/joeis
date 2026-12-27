package irvine.oeis.a377;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A377479 Decimal expansion of the smallest positive real root of the equation cos(x) + x*sin(x) = 0.
 * @author Gregory Morse
 */
public class A377479 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A377479() {
    super(1, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.cos().add(x.multiply(x.sin()));
      }
    }.inverseMonotone(CR.TWO, CR.THREE).execute(CR.ZERO));
  }
}

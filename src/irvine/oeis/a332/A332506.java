package irvine.oeis.a332;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A332506 Decimal expansion of the number snc(2 Pi), where snc is the sine-normal-to-cosine function; see A332500.
 * @author Gregory Morse
 */
public class A332506 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A332506() {
    super(1, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.add(x.cos());
      }
    }.inverseMonotone(CR.FIVE, CR.TAU).execute(CR.TAU));
  }
}

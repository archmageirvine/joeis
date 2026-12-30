package irvine.oeis.a332;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A332504 Decimal expansion of the number u in [0,2 Pi] such that snc(u) = 0, where snc is the sine-normal-to-cosine function; see A332500.
 * @author Gregory Morse
 */
public class A332504 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A332504() {
    super(0, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.add(x.cos().multiply(x.sin().subtract(1)));
      }
    }.inverseMonotone(CR.ZERO, CR.ONE).execute(CR.ZERO));
  }
}

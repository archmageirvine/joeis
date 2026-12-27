package irvine.oeis.a348;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A348293 Decimal expansion of x-coordinate of the intersection of y = sin(x) and y = arctan(x) in the first quadrant.
 * @author Gregory Morse
 */
public class A348293 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A348293() {
    super(1, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.sin().tan().subtract(x);
      }
    }.inverseMonotone(CR.valueOf(1.55), CR.HALF_PI).execute(CR.ZERO));
  }
}

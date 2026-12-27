package irvine.oeis.a348;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A348564 Decimal expansion of the distance between the centers of two unit-radius circles such that the position of centroid of each of the two lunes created by their intersection is on its boundary.
 * @author Gregory Morse
 */
public class A348564 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A348564() {
    super(0, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.cos().subtract(1).inverse().add(2).multiply(CR.PI).add(x.multiply(2).sin()).subtract(x.multiply(2));
      }
    }.inverseMonotone(CR.valueOf(1.3), CR.valueOf(1.4)).execute(CR.ZERO).cos().multiply(2));
  }
}

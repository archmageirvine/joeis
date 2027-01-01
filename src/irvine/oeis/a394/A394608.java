package irvine.oeis.a394;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A394608 Decimal expansion of the median of the distribution of distances between two points in a unit square.
 * @author Gregory Morse
 */
public class A394608 extends DecimalExpansionSequence {

  private static CR value() {
    final CR t = new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.square().multiply(x.multiply(3).subtract(16).multiply(x).add(CR.PI.multiply(6))).subtract(3);
      }
    }.inverseMonotone(CR.ZERO, CR.ONE).execute(CR.ZERO);
    return t;
  }

  /** Construct the sequence. */
  public A394608() {
    super(0, value());
  }
}

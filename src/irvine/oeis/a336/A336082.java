package irvine.oeis.a336;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A336082 Decimal expansion of the arclength on the unit circle such that the corresponding chord separates the interior into segments having 2 = ratio of segment areas; see Comments.
 * @author Gregory Morse
 */
public class A336082 extends DecimalExpansionSequence {

  protected A336082(final int ratio) {
    super(1, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.subtract(x.sin());
      }
    }.inverseMonotone(CR.ZERO, CR.PI).execute(CR.PI.multiply(2).divide(ratio + 1)));
  }

  /** Construct the sequence. */
  public A336082() {
    this(2);
  }
}

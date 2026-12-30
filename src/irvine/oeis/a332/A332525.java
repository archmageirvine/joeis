package irvine.oeis.a332;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A332525 Decimal expansion of the minimal distance between (0,0) and the branch of the graph of y = tan x that passes through (Pi, 0).
 * @author Gregory Morse
 */
public class A332525 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A332525() {
    this(CR.ZERO, 1);
  }

  /**
   * Distance to the branch through pi, scaled for symmetric points.
   * @param a reference abscissa on the x-axis
   * @param scale distance multiplier
   */
  protected A332525(final CR a, final int scale) {
    super(1, distance(a).multiply(scale));
  }

  private static CR distance(final CR a) {
    final CR t = new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.add(x.tan().divide(x.cos().square()));
      }
    }.inverseMonotone(CR.TWO, CR.THREE).execute(a);
    return t.subtract(a).square().add(t.tan().square()).sqrt();
  }
}

package irvine.oeis.a332;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A332501 Decimal expansion of the number u' in [0,2 Pi] such that the line normal to the graph of y = sin x at (u', sin u') passes through the point (3 Pi/4,0).
 * @author Gregory Morse
 */
public class A332501 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A332501() {
    this(1, CR.PI.multiply(3).divide(4));
  }

  /**
   * Abscissa where the normal to sine passes through (a, 0).
   * @param offset first index
   * @param a intercept
   */
  protected A332501(final int offset, final CR a) {
    super(offset, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.add(x.multiply(2).sin().divide(2));
      }
    }.inverseMonotone(CR.ZERO, CR.PI).execute(a));
  }
}

package irvine.oeis.a197;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197589 Decimal expansion of least x&gt;0 satisfying f(x)=m/2, where m is the maximal value of the function f(x)=cos(x)^2+sin(2x)^2.
 * @author Gregory Morse
 */
public class A197589 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A197589() {
    this(1, 2, CR.valueOf(25).divide(32), 11);
  }

  /**
   * First crossing on the decreasing branch after the first peak.
   * @param offset first index
   * @param c angular frequency
   * @param level target value
   * @param k lower endpoint in tenths
   */
  protected A197589(final int offset, final int c, final CR level, final int k) {
    super(offset, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.cos().square().add(x.multiply(c).sin().square());
      }
    }.inverseMonotone(CR.valueOf(k).divide(10), CR.valueOf(k + 1).divide(10)).execute(level));
  }
}

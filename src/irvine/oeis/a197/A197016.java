package irvine.oeis.a197;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197016 Decimal expansion of the radius of the circle tangent to the curve y=cos(x) and to the positive x and y axes.
 * @author Gregory Morse
 */
public class A197016 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A197016() {
    this(1, 1, 1, 6);
  }

  /**
   * Circle with center (ar, br) tangent to y = cos(cx).
   * @param c angular frequency
   * @param a horizontal center multiplier
   * @param b vertical center multiplier
   * @param k lower endpoint of the contact interval in tenths
   */
  protected A197016(final int c, final int a, final int b, final int k) {
    super(0, radius(c, a, b, k));
  }

  private static CR radius(final int c, final int a, final int b, final int k) {
    // At contact (x,y) = r ((a,b) + (s,1)/h), where s = -y' and h = hypot(s,1).
    final CR x = new UnaryCrFunction() {
      @Override
      public CR execute(final CR t) {
        final CR ct = t.multiply(c);
        final CR s = ct.sin().multiply(c);
        final CR h = s.square().add(1).sqrt();
        return t.multiply(h.multiply(b).add(1)).subtract(ct.cos().multiply(h.multiply(a).add(s)));
      }
    }.inverseMonotone(CR.valueOf(k).divide(10), CR.valueOf(k + 1).divide(10)).execute(CR.ZERO);
    final CR cx = x.multiply(c);
    final CR h = cx.sin().multiply(c).square().add(1).sqrt();
    return cx.cos().multiply(h).divide(h.multiply(b).add(1));
  }
}
